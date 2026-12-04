/*
 * Copyright (C) 2014-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.phive.peppol;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.schematron.api.xslt.processor.ISchematronXsltProcessor;
import com.helger.schematron.phoxtrot.PhoxtrotXsltProcessor;
import com.helger.schematron.saxon.SaxonXsltProcessor;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Peppol Network Reporting validation configuration
 *
 * @author Philip Helger
 * @since 2.1.17
 */
@Immutable
public final class PeppolValidationReporting
{
  /** The XSLT processor for rules that are executed faster with Saxon */
  private static final ISchematronXsltProcessor XSLT_SAXON = new SaxonXsltProcessor ();
  /** The XSLT processor for rules that are executed faster with phoxtrot (or that Saxon cannot compile) */
  private static final ISchematronXsltProcessor XSLT_PHOXTROT = new PhoxtrotXsltProcessor ();

  public static final String GROUP_ID = "eu.peppol.reporting";

  // EUSR

  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_EUSR_V114 = DVRHelper.createCoordinate (GROUP_ID, "eusr", "1.1.4");
  public static final DVRCoordinate VID_OPENPEPPOL_EUSR_V115 = DVRHelper.createCoordinate (GROUP_ID, "eusr", "1.1.5");

  // TSR

  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TSR_V104 = DVRHelper.createCoordinate (GROUP_ID, "tsr", "1.0.4");
  public static final DVRCoordinate VID_OPENPEPPOL_TSR_V105 = DVRHelper.createCoordinate (GROUP_ID, "tsr", "1.0.5");

  private PeppolValidationReporting ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidationReporting.class.getClassLoader ();
  }

  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final String BASE_PATH_XSD = "external/schemas/";
    final String BASE_PATH_SCH = "external/schematron/reporting/";

    // EUSR
    {
      final ClassPathResource aXSD11 = new ClassPathResource (BASE_PATH_XSD +
                                                              "peppol-end-user-statistics-reporting-1.1.xsd",
                                                              _getCL ());

      final MapBasedNamespaceContext aNsCtx = new MapBasedNamespaceContext ().setDefaultNamespaceURI ("urn:fdc:peppol:end-user-statistics-report:1.1");

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_EUSR_V114)
                   .displayName ("Peppol End User Statistics Report v1.1.4")
                   .deprecated ()
                   .addXSD (aXSD11)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "eusr/1.1.4/xslt/peppol-end-user-statistics-reporting-1.1.4.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 XSLT_PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_EUSR_V115)
                   .displayName ("Peppol End User Statistics Report v1.1.5")
                   .notDeprecated ()
                   .addXSD (aXSD11)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "eusr/1.1.5/xslt/peppol-end-user-statistics-reporting-1.1.5.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 XSLT_PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // TSR
    {
      final ClassPathResource aXSD101 = new ClassPathResource (BASE_PATH_XSD +
                                                               "peppol-transaction-statistics-reporting-1.0.1.xsd",
                                                               _getCL ());

      final MapBasedNamespaceContext aNsCtx = new MapBasedNamespaceContext ().setDefaultNamespaceURI ("urn:fdc:peppol:transaction-statistics-report:1.0");

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TSR_V104)
                   .displayName ("Peppol Transaction Statistics Report v1.0.4")
                   .deprecated ()
                   .addXSD (aXSD101)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "tsr/1.0.4/xslt/peppol-transaction-statistics-reporting-1.0.4.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 XSLT_SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TSR_V105)
                   .displayName ("Peppol Transaction Statistics Report v1.0.5")
                   .notDeprecated ()
                   .addXSD (aXSD101)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "tsr/1.0.5/xslt/peppol-transaction-statistics-reporting-1.0.5.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 XSLT_SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }
  }
}
