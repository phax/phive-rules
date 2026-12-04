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

import java.time.LocalDate;
import java.time.Month;
import java.time.OffsetDateTime;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.base.version.Version;
import com.helger.datetime.helper.PDTFactory;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.schematron.api.xslt.processor.ISchematronXsltProcessor;
import com.helger.schematron.phoxtrot.PhoxtrotXsltProcessor;
import com.helger.schematron.saxon.SaxonXsltProcessor;
import com.helger.ubl21.UBL21Marshaller;
import com.helger.ubl23.UBL23Marshaller;

/**
 * OpenPeppol validation artefacts release May 2026.<br>
 * Covers Peppol BIS Billing 3.0.21 (including the 3.0.22 hotfix of 2026-10-28, mandatory from
 * 2026-12-14), Peppol BIS Self-Billing 3.0.2 and Peppol BIS 3.0.17 (Upgrade-3 Post-Award).<br>
 * Publication date: 2026-05-18.<br>
 * Mandatory use from: Monday 2026-08-17
 *
 * @author Philip Helger
 */
@Immutable
public final class PeppolValidation2026_05
{
  /** The XSLT processor for rules that are executed faster with Saxon */
  private static final ISchematronXsltProcessor XSLT_SAXON = new SaxonXsltProcessor ();
  /** The XSLT processor for rules that are executed faster with phoxtrot (or that Saxon cannot compile) */
  private static final ISchematronXsltProcessor XSLT_PHOXTROT = new PhoxtrotXsltProcessor ();

  // Standard resources
  public static final Version PEPPOL_VALIDATION_ARTEFACT_VERSION = new Version (2026, 5, 0);
  public static final String VERSION_STR = PEPPOL_VALIDATION_ARTEFACT_VERSION.getAsString (false);
  public static final LocalDate VALID_PER = PDTFactory.createLocalDate (2026, Month.AUGUST, 17);
  public static final OffsetDateTime VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (VALID_PER);

  // Standard
  public static final String GROUP_ID = "eu.peppol.bis3";
  // Billing 3.0.21 + 3.0.22 hotfix
  public static final DVRCoordinate VID_OPENPEPPOL_INVOICE_UBL_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "invoice",
                                                                                                VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_CREDIT_NOTE_UBL_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "creditnote",
                                                                                                    VERSION_STR);
  // Self-Billing 3.0.2
  public static final DVRCoordinate VID_OPENPEPPOL_INVOICE_SELF_BILLING_UBL_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                             "invoice-self-billing",
                                                                                                             VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_CREDIT_NOTE_SELF_BILLING_UBL_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                 "creditnote-self-billing",
                                                                                                                 VERSION_STR);
  // BIS 3.0.17 (Upgrade-3 / Post-Award)
  public static final DVRCoordinate VID_OPENPEPPOL_ORDER_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "order",
                                                                                          VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_DESPATCH_ADVICE_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "despatch-advice",
                                                                                                    VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_CATALOGUE_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                              "catalogue",
                                                                                              VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_CATALOGUE_RESPONSE_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "catalogue-response",
                                                                                                       VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_MLR_V3 = DVRHelper.createCoordinate (GROUP_ID, "mlr", VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_ORDER_RESPONSE_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "order-response",
                                                                                                   VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_PUNCH_OUT_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                              "punch-out",
                                                                                              VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_ORDER_AGREEMENT_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "order-agreement",
                                                                                                    VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_INVOICE_MESSAGE_RESPONSE_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                             "invoice-message-response",
                                                                                                             VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_ORDER_CHANGE_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "order-change",
                                                                                                 VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_ORDER_CANCELLATION_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "order-cancellation",
                                                                                                       VERSION_STR);
  public static final DVRCoordinate VID_OPENPEPPOL_ORDER_RESPONSE_ADVANCED_V3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                            "order-response-advanced",
                                                                                                            VERSION_STR);

  // Shared between all init methods
  private static final String SUFFIX_VERSION = " (" + VERSION_STR + ")";
  private static final String PREFIX_XSLT = "external/schematron/openpeppol/" + VERSION_STR + "/xslt/";

  private PeppolValidation2026_05 ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidation2026_05.class.getClassLoader ();
  }

  /**
   * Register only the Peppol BIS Billing and Self-Billing validation execution sets.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initBilling (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    // See https://docs.peppol.eu/poacc/billing/3.0/release-notes/
    final String sAkaVersionBilling = " (aka BIS Billing 3.0.22)";
    // See https://docs.peppol.eu/poacc/self-billing/3.0/release-notes/
    final String sAkaVersionSelfBilling = " (aka BIS Self-Billing 3.0.2)";

    final IReadableResource INVOICE_UBL_CEN = new ClassPathResource (PREFIX_XSLT + "CEN-EN16931-UBL.xslt", _getCL ());
    final IReadableResource INVOICE_UBL_PEPPOL = new ClassPathResource (PREFIX_XSLT + "PEPPOL-EN16931-UBL.xslt",
                                                                        _getCL ());
    final IReadableResource INVOICE_UBL_PEPPOL_SB = new ClassPathResource (PREFIX_XSLT + "PEPPOL-EN16931-UBL-SB.xslt",
                                                                           _getCL ());

    // Peppol BIS Billing 3.0.22 (hotfix)
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_INVOICE_UBL_V3)
                 .displayName ("OpenPeppol UBL Invoice" + SUFFIX_VERSION + sAkaVersionBilling)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_CEN,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_PEPPOL,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_CREDIT_NOTE_UBL_V3)
                 .displayName ("OpenPeppol UBL Credit Note" + SUFFIX_VERSION + sAkaVersionBilling)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_CEN,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_PEPPOL,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);

    // Peppol BIS Self-Billing 3.0.2
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_INVOICE_SELF_BILLING_UBL_V3)
                 .displayName ("OpenPeppol UBL Invoice Self-Billing" + SUFFIX_VERSION + sAkaVersionSelfBilling)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_CEN,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_PEPPOL_SB,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_CREDIT_NOTE_SELF_BILLING_UBL_V3)
                 .displayName ("OpenPeppol UBL Credit Note Self-Billing" + SUFFIX_VERSION + sAkaVersionSelfBilling)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_CEN,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_PEPPOL_SB,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
  }

  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");
    initBilling (aRegistry);

    // See https://docs.peppol.eu/poacc/upgrade-3/release-notes/
    final String sAkaVersionBIS = " (aka BIS 3.0.17)";

    final IReadableResource ORDER = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T01.xslt", _getCL ());
    final IReadableResource DESPATCH_ADVICE = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T16.xslt", _getCL ());
    final IReadableResource CATALOGUE = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T19.xslt", _getCL ());
    final IReadableResource CATALOGUE_RESPONSE = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T58.xslt", _getCL ());
    final IReadableResource MLR = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T71.xslt", _getCL ());
    final IReadableResource ORDER_RESPONSE = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T76.xslt", _getCL ());
    final IReadableResource PUNCH_OUT = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T77.xslt", _getCL ());
    final IReadableResource ORDER_AGREEMENT = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T110.xslt", _getCL ());
    final IReadableResource INVOICE_MESSAGE_RESPONSE = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T111.xslt",
                                                                              _getCL ());
    final IReadableResource ORDER_CHANGE = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T114.xslt", _getCL ());
    final IReadableResource ORDER_CANCELLATION = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T115.xslt", _getCL ());
    final IReadableResource ORDER_RESPONSE_ADVANCED = new ClassPathResource (PREFIX_XSLT + "PEPPOLBIS-T116.xslt",
                                                                             _getCL ());

    // Peppol BIS 3.0.17 (Upgrade-3 / Post-Award)
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_ORDER_V3)
                 .displayName ("OpenPeppol Order" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllOrderXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (ORDER,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_DESPATCH_ADVICE_V3)
                 .displayName ("OpenPeppol Despatch Advice" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllDespatchAdviceXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (DESPATCH_ADVICE,
                                                                       XSLT_SAXON,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_CATALOGUE_V3)
                 .displayName ("OpenPeppol Catalogue" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllCatalogueXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (CATALOGUE,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_CATALOGUE_RESPONSE_V3)
                 .displayName ("OpenPeppol Catalogue Response" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllApplicationResponseXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (CATALOGUE_RESPONSE,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_MLR_V3)
                 .displayName ("OpenPeppol MLR" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllApplicationResponseXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (MLR,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_ORDER_RESPONSE_V3)
                 .displayName ("OpenPeppol Order Response" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllOrderResponseXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (ORDER_RESPONSE,
                                                                       XSLT_SAXON,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_PUNCH_OUT_V3)
                 .displayName ("OpenPeppol Punch Out" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllCatalogueXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (PUNCH_OUT,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_ORDER_AGREEMENT_V3)
                 .displayName ("OpenPeppol Order Agreement" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllOrderResponseXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (ORDER_AGREEMENT,
                                                                       XSLT_SAXON,
                                                                       null))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_INVOICE_MESSAGE_RESPONSE_V3)
                 .displayName ("OpenPeppol Invoice Message Response" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL21Marshaller.getAllApplicationResponseXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_MESSAGE_RESPONSE,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    // UBL 2.3!
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_ORDER_CHANGE_V3)
                 .displayName ("OpenPeppol Order Change" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL23Marshaller.getAllOrderChangeXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl23 (ORDER_CHANGE,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    // UBL 2.3!
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_ORDER_CANCELLATION_V3)
                 .displayName ("OpenPeppol Order Cancellation" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL23Marshaller.getAllOrderCancellationXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl23 (ORDER_CANCELLATION,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
    // UBL 2.3!
    VesXmlBuilder.builder ()
                 .vesID (VID_OPENPEPPOL_ORDER_RESPONSE_ADVANCED_V3)
                 .displayName ("OpenPeppol Order Response Advanced" + SUFFIX_VERSION + sAkaVersionBIS)
                 .notDeprecated ()
                 .validFrom (VALID_PER_UTC)
                 .addXSD (UBL23Marshaller.getAllOrderResponseXSDs ())
                 .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl23 (ORDER_RESPONSE_ADVANCED,
                                                                       XSLT_PHOXTROT,
                                                                       null))
                 .registerInto (aRegistry);
  }
}
