# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**phive-rules** is a Maven multi-module project providing preconfigured validation rules for [PHIVE](https://github.com/phax/phive) (Philip Helger Integrative Validation Engine). It contains the aggregator `phive-rules-all`, the BOM `phive-rules-bom`, and one module per e-invoicing document format (EN 16931, Peppol, XRechnung, UBL.BE, etc.).

Two sibling repositories hold parts of the same ecosystem, with the same Maven group `com.helger.phive.rules` and unchanged VES coordinates:
- [phive-rules-foundations](https://github.com/phax/phive-rules-foundations) (`../phive-rules-foundations`, version line 6.x since phive-rules 5.1.0; 5.x before) — the XSD-only foundational formats. **`phive-rules` depends on it**, so it must be installed/released first.
- [phive-rules-legacy](https://github.com/phax/phive-rules-legacy) (`../phive-rules-legacy`, version line in lockstep from 4.6.0 through 4.x; phive-rules-legacy 5.0.0 builds on phive-rules 5.1.0) — the outdated rule sets: `phive-rules-peppol-legacy`, `phive-rules-oioubl-legacy` and `phive-rules-all-legacy`. **It depends on `phive-rules`**, so it is built/released last.

Full release order: `phive-rules-shared` → `phive-rules-foundations` → `phive-rules` → `phive-rules-legacy`.

Exception to "XSD-only formats live in foundations": `phive-rules-brazil` (Brazilian DF-e and NFS-e) moved from `phive-rules-foundations` (released there as 5.0.6 to 5.0.8) into this repo in 5.1.0, because its schema packages change every few weeks. That version clash is why there is no phive-rules 5.0.0: the artefact must never get a lower version than 5.0.8.

When retiring a rule set to `phive-rules-legacy`, move the registration code **and** every classpath resource it loads. Leaving XSLTs behind compiles fine and only fails at test/runtime — see `{Format}ValidationTest.testFilesExist`.

Part of the Peppol solution stack: https://github.com/phax/peppol

Every jar module exposes its own version at runtime via a `CPhiveRules<Module>Version` class in its root package (e.g. `com.helger.phive.en16931.CPhiveRulesEn16931Version.BUILD_VERSION` and `BUILD_TIMESTAMP`, `com.helger.phive.rules.all.CPhiveRulesAllVersion` in `phive-rules-all`), read from the Maven-filtered `src/main/resources/<artifactId>-version.properties` of that module via ph-commons `BuildVersionInfo.readFromClassPath` (needs ph-commons 12.9.2 or later). Each module POM filters all `*.properties` resources of that module, so do not add `.properties` files there containing `${...}` that must stay literal.

## Build Commands

```bash
mvn clean install                    # Full build (all modules)
mvn clean install -pl phive-rules-en16931   # Single module
mvn test -pl phive-rules-peppol      # Tests for one module
mvn test -pl phive-rules-peppol -Dtest=PeppolValidationTest  # Single test class
```

Java 21 is the minimum since v5.1.0 (required by phive 13, ph-schematron 11, phive-rules-shared 2 and phive-rules-foundations 6); `java.version` is set in the parent POM. CI builds/tests on 21 and 25 and deploys snapshots from 21. Use `j21 && mvn ...` locally.

## Architecture

### Module Structure

Every format module follows the same pattern:

```
phive-rules-{format}/
├── src/main/java/.../
│   ├── {Format}Validation.java              # Registers validation rule sets (init… methods)
│   └── {Format}ValidationSPI.java           # SPI impl (IValidationRulesRegistrarSPI)
├── src/main/resources/
│   ├── META-INF/services/com.helger.phive.rules.shared.IValidationRulesRegistrarSPI  # SPI registration
│   └── external/schematron/                 # Pre-compiled XSLT rules
├── src/test/java/.../
│   ├── {Format}ValidationTest.java
│   ├── ValidationExecutionManagerFuncTest.java
│   ├── SPITest.java
│   └── mock/CTestFiles.java                # Test file loading utility
└── src/test/resources/external/
    ├── rule-source/                         # Original .sch Schematron files
    └── test-files/{version}/                # Sample XML documents
```

### Shared helpers: `phive-rules-shared`

The shared helpers used by all format modules live in the external `phive-rules-shared` artefact (package `com.helger.phive.rules.shared`, sibling repo `../phive-rules-shared`). The former deprecated shim module `phive-rules-api` was removed in v5.1.0.
- `DVRHelper` — creates `DVRCoordinate` instances with version parsing
- `PhiveRulesHelper` — `createXslt1/2/3 (res, nsCtx, xsltProcessor, timeZone)` for prebuilt XSLT executors; `requireVESID (registry, coord)` looks up a prerequisite VES and throws `PhiveRulesInitializationException` if it is not yet registered
- `PhiveRulesUBLHelper` / `PhiveRulesCIIHelper` — format-specific XSLT executors with the matching namespace context (`createXslt2Ubl21 (res, xsltProcessor, timeZone)`, `createXslt2CiiD16B (...)` etc.; the old `createXSLT_UBL21 (res)` style methods are deprecated)
- `PhiveRulesXsltProcessor` — the two shared, immutable XSLT processor instances `SAXON` and `PHOXTROT` (since 2.0.0)
- `PhiveRulesTestHelper` — test utilities: `isContentCorrect (executor)`, and on a whole VES registry `getAllMissingRuleResources`, `getAllIncorrectRuleResources` and `getAllTestFileFailures (registry, testFiles[, afterEachFile])`. They return lists of failure messages (no JUnit dependency); every module's `{Format}ValidationTest` (`testFilesExist`, `testSchematronsValid`) and `ValidationExecutionManagerFuncTest` just assert that these lists are empty
- `IValidationRulesRegistrarSPI` — the SPI every rule module implements; `ValidationRulesRegistrar.registerAllValidationRules (registry)` discovers and registers all of them from the classpath

### Validation Registration Pattern

Each `{Format}Validation.java` class:
1. Defines `GROUP_ID` and version constants
2. Creates `DVRCoordinate` constants (e.g., `VID_UBL_130`) via `DVRHelper.createCoordinate()`
3. Provides `init…(IValidationExecutorSetRegistry<IValidationSourceXML>)` that registers each VES via the phive builder:
   ```java
   VesXmlBuilder.builder ()
                .vesID (VID_…)
                .displayNamePrefix ("…")
                .addXSD (…)
                .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt, PhiveRulesXsltProcessor.PHOXTROT, null))
                .registerInto (aRegistry);
   ```
   Mark superseded VES with `.deprecated ()`.
   An executor with an additional prerequisite can be derived with `new ValidationExecutorSchematronBuilder (existingExecutor).prerequisiteXPath (...)` since phive 13.0.1. In 13.0.0 the copy constructor only took the namespace context from an existing prerequisite, so the new prerequisite XPath had no namespace bindings and silently evaluated to `false` - therefore the SBDH envelope classes build their executor directly with `ValidationExecutorSchematronBuilder.xslt2 (res).namespaceContext (...).prerequisiteXPath (...)`.
   Cross-module prerequisites (e.g. an EN 16931 VES that a CIUS builds on) are fetched with `PhiveRulesHelper.requireVESID (aRegistry, coord)`, which throws `PhiveRulesInitializationException` if the prerequisite is not yet registered.

### XSLT processor and time zone (since v5.1.0)

Every `createXslt…` call passes the XSLT processor explicitly - `PhiveRulesXsltProcessor.SAXON` or `PhiveRulesXsltProcessor.PHOXTROT` from `phive-rules-shared` - plus a time zone (`null` = system default). The processors are immutable, so all modules share these two instances. Never create a processor instance inline. The per-module package-private `CXsltProcessor` classes of the 5.1.0 development phase were removed.
- The processor was chosen per XSLT by a benchmark over the test files (Saxon vs phoxtrot, identical results required): phoxtrot unless it was more than 5% slower in steady state; Saxon for XSLTs without test files. Re-checked with phoxtrot 0.5.2 (phoxtrot `docs/benchmarks/2026-12-05-phive-rules-0.5.2.md`): Saxon to phoxtrot when phoxtrot is no longer more than 5% slower, phoxtrot back to Saxon only when Saxon is more than 10% faster (single runs, the margin avoids switching on noise). A call site that registers several XSLTs (loops, as in ZUGFeRD) is decided on their summed times. Every switch back to Saxon was measured again with phoxtrot 0.6.0 (2 forks); 12 of 15 XSLTs were not more than 10% slower on phoxtrot and stayed on it. When adding a new version of a rule set, carry over the processor of the previous version, and use phoxtrot if Saxon cannot compile the XSLT.
- Saxon 13.1 cannot compile some XSLTs (`IllegalStateException: Bad parent pointer in expression tree`, in its loop lifting optimisation): OIOUBL 1.17.2, France CTC Flux2 0.1/1.2.0 and EHF T10/T14 - these must stay on phoxtrot until Saxon is fixed ([Saxon issue 7357](https://saxonica.plan.io/issues/7357)).
- XSLTs that use `current-date()`, `current-dateTime()` or `implicit-timezone()` get the time zone of the issuing country (public `TIME_ZONE_SA`, `TIME_ZONE_NO`, `TIME_ZONE_TR`, `TIME_ZONE_OM` constants in `ZATCAValidation`, `EHFValidationG2`, `TurkeyEFaturaValidation`, `PeppolValidationPintOM`). Check new XSLTs for these functions (`.xslt` and `.xsl` files).

### SPI Auto-Registration & Aggregators

Every rule module also ships a `{Format}ValidationSPI` implementing `com.helger.phive.rules.shared.IValidationRulesRegistrarSPI` (annotated `@IsSPIImplementation`, listed in `src/main/resources/META-INF/services/com.helger.phive.rules.shared.IValidationRulesRegistrarSPI`). Its `registerValidationRules` delegates to the module's `init…` method(s).

- **Prerequisites & ordering:** a module that depends on another module's VES overrides `getAllPrerequisites()` to return those `DVRCoordinate`s, sharing the same constants its `init…` method requires (declared as a static `getAllPrerequisites()` on the `{Format}Validation` class). `ValidationRulesRegistrar.registerAllValidationRules (registry)` discovers all SPIs via `ServiceLoader` and, because load order is non-deterministic, only registers a module once all its prerequisites are present — deferring and retrying the others in later rounds, and throwing `IllegalStateException` if a full round makes no progress.
- **Aggregators:** `phive-rules-all` (`PhiveRulesValidation.initPhiveRules`) imperatively registers all current modules in the correct order. The legacy counterpart `phive-rules-all-legacy` (`PhiveRulesLegacyValidation.initPhiveRulesLegacy`) lives in `../phive-rules-legacy` since v4.6.0. Aggregator modules do NOT ship an SPI themselves.

When adding a module, wire all three: the `init…` method, the `{Format}ValidationSPI` + its `META-INF/services` file, and — if it has cross-module prerequisites — a static `getAllPrerequisites()`. Also register it in `phive-rules-all` (pom dependency + a call in `initPhiveRules`), and add it to the `<dependencyManagement>` of `phive-rules-bom` (the Maven BOM of all artefacts of this repo, since v4.7.0).

### Naming new VES Coordinates

When adding a new module or a new VES coordinate, follow the **DVR Coordinate naming conventions** in `../ph-diver/README.md` (section "Naming Best Practices for Group ID and Artefact ID"): reverse-DNS lowercase Group IDs rooted on the owner (ISO country code, `org.`, `un.`, `eu.`, or reverse domain); lowercase kebab-case Artefact IDs that describe the artefact itself with no version number embedded; keep IDs stable across releases so pseudo-versions (`latest`, `latest-release`) work. Existing modules (`eu.cen.en16931`, `de.xrechnung`, `at.ebinterface`, `nl.setu`, `hu.gov.nav.osa`, `tr.efatura`, …) demonstrate the expected style.

### Key Dependencies

| Dependency | Purpose |
|---|---|
| `phive-bom` (13.0.1) | PHIVE validation engine |
| `ph-schematron` (11.2.0) | Schematron processing (Saxon 13 and phoxtrot as XSLT processors) |
| `phoxtrot` (0.6.0) | Pure Java XSLT processor; its BOM is imported before the ph-schematron BOM to get a newer version than ph-schematron's |
| `ph-ubl` (10.3.0) | OASIS UBL bindings |
| `ph-cii` (4.1.4) | UN/CEFACT CII bindings |
| `peppol-commons` (13.4.1) | Peppol utilities |
| `ph-commons` (12.9.0) | Core utilities (collections, IO, etc.) |

### Module Dependencies

- `phive-rules-shared` (external, from the standalone `phive-rules-shared` project, 2.x since v5.1.0) — base for all modules
- `phive-rules-en16931` — prerequisite for many country-specific modules
- `phive-rules-brazil` is standalone and XSD only (no Schematron, so no XSLT processor or time zone): Brazilian DF-e (NF-e, CT-e, MDF-e, NFCom, NF3e, BP-e, NFAg, NFGas) and NFS-e Padrão Nacional; XSDs under `external/schemas/<format>/<schema package>/`, DVR version = layout version + schema package classifier (e.g. `4.0.0-pl010h_v1_03`); a new package is a new DVR version and the previous one is deprecated. Details per format in `phive-rules-brazil/docs/README.md`
- `phive-rules-peppol` depends on `en16931`; `PeppolValidationSbdhEnvelope2026_05` / `PeppolValidationSbdhEnvelope2026_11` (Group ID `org.peppol.bis3.sbdh-envelope`) validate BIS Billing/Self-Billing documents inside an SBDH by applying the existing `eu.peppol.bis3` VES of the same version on the payload via phive's `VesXmlBuilder.addPartialVES` (`ValidationExecutorPartial`), so each must be registered after its `PeppolValidationYYYY_MM` - carry it over (new class) with every Peppol release. Upcoming Peppol releases are published below a quarter path (e.g. `https://docs.peppol.eu/poacc/billing/3.0/2026-Q4/`) before they replace the constant pages; in-place hotfixes (e.g. 3.0.22-hotfix) are applied to the current coordinate. `PeppolValidationBisSGSbdhEnvelope` (Group ID `org.peppol.bis3.sg.sbdh-envelope`, since 5.1.4) applies the SG BIS Billing VES of the same version (`eu.peppol.bis3.sg.ubl`) on the payload of an SBDH via `addPartialVES`, plus the `SG-Envelope-Rules.sch` that ships in the SG BIS Schematron ZIP since 3.0.18, so it is registered after `PeppolValidationBisSG` (in `PeppolValidation.initStandard`) and needs a new version block with every SG BIS release
- `phive-rules-peppol-pint` is standalone (all PINT specifications, Group IDs `org.peppol.pint[.<country>]`); `PeppolValidationPintSGSbdhEnvelope` (Group ID `org.peppol.pint.sg.sbdh-envelope`, since 5.1.3) applies the PINT SG VES of the same version on the payload of an SBDH via `addPartialVES`, plus the SG envelope Schematron that ships with PINT SG, so it is registered after `PeppolValidationPintSG` and needs a new version block with every PINT SG release that contains `SG-Envelope-Rules.sch`. Upcoming PINT releases are published below `/upcoming/` (e.g. `https://docs.peppol.eu/poac/sg/upcoming/`) before they replace the constant pages; they are added as new versions with `validFrom` = mandatory date while the previous version stays active
- `phive-rules-peppol-logistics` is standalone (Peppol Logistics, UBL 2.1/2.3/2.4); its VES versions are per transaction, not per release
- `phive-rules-energieefactuur` depends on `simplerinvoicing`
- `phive-rules-ehf` depends on `en16931` (EHF Self-Billing is based on the EN 16931 UBL VES) and on `peppol` (the EHF G3 Invoice and Credit Note `no.ehf.g3:invoice` / `no.ehf.g3:creditnote` are read-only aliases with the same version, created generically by `EHFValidationG3Billing` for every non-deprecated `eu.peppol.bis3:invoice` / `creditnote` VES already in the registry - no change is needed there for a new Peppol release, unless `PeppolValidation2026_05` used in its prerequisites moves to legacy), so `EHFValidation.initEHF` must run after `PeppolValidation.initStandard`
- `phive-rules-zugferd` ships a locally patched `2.5.2-ph1` Extended VES (rule `BR-FXEXT-08` rewritten for performance in `rule-source/2.5.2-ph1/FACTUR-X_EXTENDED.sch`; reuses the 2.5.2 XSD and test files). An unknown qualifier like `-ph1` sorts *after* the plain version in `DVRVersion`, so it is what `latest` resolves to. ZUGFeRD 2.6 / Factur-X 1.10.0 contains this rewrite upstream, so there is no `2.6-ph1`; check `BR-FXEXT-08` again when a newer version is added. ZUGFeRD-to-Factur-X version mappings live in `ZUGFERD_TO_FACTURX_MAP` (2.6 maps to `1.10.0`).
- `phive-rules-singapore` (IRAS GST InvoiceNow, Group ID `sg.gov.iras`) validates the complete SBDH envelope; the DVR version is the date of the last changelog entry of the IRAS package. It ships a locally patched `2026.12.7-ph1` (rule `IRASC5-102` evaluated per payload, because upstream fails with XPTY0004 on bulk submissions; rule source `rule-source/invoicenow-gst/2026.12.7-ph1`, reuses the 2026.12.7 test files). Check `IRASC5-102` again with every new IRAS package and only add a new `-ph1` if it is still broken
- `phive-rules-oioubl` is consumed by `phive-rules-oioubl-legacy` (other repo) for its OIOUBL UtilityStatement XSDs

## Imports & Annotations

This codebase uses **ph-commons 12.x** (restructured packages) and **JSpecify** nullness annotations. When writing or editing Java:
- Nullness: `org.jspecify.annotations.{NonNull,Nullable}` — never `javax.annotation.*` or `jakarta.annotation.*`.
- Core utilities live under `com.helger.base.*` and `com.helger.annotation.*` (e.g. `com.helger.annotation.Nonempty`, `com.helger.annotation.concurrent.Immutable`, `com.helger.base.enforce.ValueEnforcer`) — not the old monolithic `com.helger.commons.*`.
- Match the imports of a neighbouring `{Format}Validation.java` when in doubt.

## Schematron Rules

Validation rules are pre-compiled: `.sch` → `.xslt` via `ph-schematron-maven-plugin`. The compiled XSLT files are committed to the repository under `src/main/resources/external/schematron/`. The plugin is disabled by default in module POMs (commented out); run it manually when updating rules.

## Testing

- **Framework:** JUnit 4
- **Test logging:** SLF4J Simple (`simplelogger.properties` in test resources)
- Each module has `SPITest`, format-specific validation tests, and functional tests running against real XML documents under `src/test/resources/external/test-files/`

## Packaging

All format modules produce plain JARs (`<packaging>jar</packaging>`). OSGi bundling was removed in v4.3.1.
