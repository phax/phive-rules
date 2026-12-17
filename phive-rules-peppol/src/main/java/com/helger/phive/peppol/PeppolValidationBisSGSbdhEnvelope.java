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

import java.time.OffsetDateTime;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.Nonempty;
import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.partial.PartialContext;
import com.helger.phive.xml.partial.ValidationExecutorPartial;
import com.helger.phive.xml.schematron.SchematronNamespaceBeautifier;
import com.helger.phive.xml.schematron.ValidationExecutorSchematron;
import com.helger.phive.xml.schematron.ValidationExecutorSchematronBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.phive.xml.xsd.ValidationExecutorXSD;
import com.helger.sbdh.CSBDH;
import com.helger.ubl21.EUBL21DocumentType;
import com.helger.ubl21.UBL21NamespaceContext;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Peppol BIS Billing Singapore (SG) documents enveloped in a Peppol Business Message Envelope
 * (SBDH).
 * <p>
 * The validated document is the complete SBDH envelope (<code>StandardBusinessDocument</code>).
 * Each VES consists of:
 * <ol>
 * <li>the XML Schema of the SBDH header - the header must be present, so an unwrapped business
 * document is rejected</li>
 * <li>all executors of the respective SG BIS Billing VES of the same version (XML Schema and
 * Schematrons), applied on the contained business document only, which must be present exactly
 * once</li>
 * <li>the "SG Envelope Rules" Schematron (rules <code>BR-SBDH-1</code> and <code>BR-SBDH-2</code>,
 * both warnings), checking that the SBDH receiver and sender match the endpoint IDs of the business
 * document (case-insensitive, ignoring leading and trailing whitespace of the values). The
 * Schematron itself restricts the rules to the Singapore billing customizations.</li>
 * </ol>
 *
 * @author Philip Helger
 * @since 5.1.4
 */
@Immutable
public final class PeppolValidationBisSGSbdhEnvelope
{
  public static final String GROUP_ID = "org.peppol.bis3.sg.sbdh-envelope";

  // 2026.12 (aka BIS 3.0.18) - published 2026-12-07, mandatory from 2027-03-07
  public static final DVRCoordinate VID_SBDH_INVOICE_2026_12 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "invoice",
                                                                                           "2026.12");
  public static final DVRCoordinate VID_SBDH_CREDIT_NOTE_2026_12 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                               "creditnote",
                                                                                               "2026.12");

  private PeppolValidationBisSGSbdhEnvelope ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidationBisSGSbdhEnvelope.class.getClassLoader ();
  }

  private static void _register (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry,
                                 @NonNull final MapBasedNamespaceContext aNSCtx,
                                 @NonNull final ValidationExecutorSchematron aEnvelopeRules,
                                 @NonNull final DVRCoordinate aVESID,
                                 @NonNull @Nonempty final String sDisplayName,
                                 @NonNull final OffsetDateTime aValidFrom,
                                 @NonNull final DVRCoordinate aBaseVESID,
                                 @NonNull @Nonempty final String sPayloadXPath)
  {
    final IValidationExecutorSet <IValidationSourceXML> aBaseVES = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                  aBaseVESID);
    VesXmlBuilder.builder ()
                 .vesID (aVESID)
                 .displayName (sDisplayName)
                 .notDeprecated ()
                 .validFrom (aValidFrom)
                 // The SBDH header must be present - this is what makes an unwrapped document fail
                 .addExecutorsManually (new CommonsArrayList <> (ValidationExecutorPartial.create (ValidationExecutorXSD.create (CSBDH.SBDH_XSDS),
                                                                                                   PartialContext.builder ()
                                                                                                                 .xpath ("/sh:StandardBusinessDocument/sh:StandardBusinessDocumentHeader",
                                                                                                                         aNSCtx)
                                                                                                                 .exactNodeCount (1)
                                                                                                                 .build ())))
                 // Envelope Schematron
                 .addSchematron (aEnvelopeRules)
                 // The business document is validated with the existing SG BIS Billing VES
                 .addPartialVES (aBaseVES,
                                 PartialContext.builder ().xpath (sPayloadXPath, aNSCtx).exactNodeCount (1).build (),
                                 null)
                 .registerInto (aRegistry);
  }

  /**
   * Register the SG BIS Billing SBDH envelope validation execution sets. The respective SG BIS
   * Billing VES must already be registered.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   * @see PeppolValidationBisSG#init(IValidationExecutorSetRegistry)
   */
  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    // The rules address the SBDH envelope as well as the contained Invoice and Credit Note
    final MapBasedNamespaceContext aNSCtx = UBL21NamespaceContext.getInstance ().getClone ();
    aNSCtx.addMapping ("sh", CSBDH.SBDH_NS);
    aNSCtx.addMapping ("ubl", EUBL21DocumentType.INVOICE.getRootElementNamespaceURI ());
    aNSCtx.addMapping ("cn", EUBL21DocumentType.CREDIT_NOTE.getRootElementNamespaceURI ());
    SchematronNamespaceBeautifier.addMappings (aNSCtx);

    final String BASE_PATH = "external/schematron/peppol-sg/";

    // 2026.12
    {
      final ValidationExecutorSchematron aEnvelopeRules = ValidationExecutorSchematronBuilder.xslt2 (new ClassPathResource (BASE_PATH +
                                                                                                                            "2026.12/xslt/SG-Envelope-Rules.xslt",
                                                                                                                            _getCL ()))
                                                                                             .namespaceContext (aNSCtx)
                                                                                             .xsltProcessor (PhiveRulesXsltProcessor.PHOXTROT)
                                                                                             .build ();
      _register (aRegistry,
                 aNSCtx,
                 aEnvelopeRules,
                 VID_SBDH_INVOICE_2026_12,
                 "SG Peppol BIS3 Invoice (UBL) in SBDH 2026.12 (aka BIS 3.0.18)",
                 PeppolValidationBisSG.VALID_PER_UTC_2026_12,
                 PeppolValidationBisSG.VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2026_12,
                 "/sh:StandardBusinessDocument/ubl:Invoice");
      _register (aRegistry,
                 aNSCtx,
                 aEnvelopeRules,
                 VID_SBDH_CREDIT_NOTE_2026_12,
                 "SG Peppol BIS3 Credit Note (UBL) in SBDH 2026.12 (aka BIS 3.0.18)",
                 PeppolValidationBisSG.VALID_PER_UTC_2026_12,
                 PeppolValidationBisSG.VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2026_12,
                 "/sh:StandardBusinessDocument/cn:CreditNote");
    }
  }
}
