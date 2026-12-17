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
import com.helger.datetime.helper.PDTFactory;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.ubl21.EUBL21DocumentType;
import com.helger.ubl21.UBL21Marshaller;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Peppol Singapore (SG) validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class PeppolValidationBisSG
{
  public static final String GROUP_ID_BIS_BILLING = "eu.peppol.bis3.sg.ubl";
  public static final String GROUP_ID_ORDER_BALANCE = "org.peppol.sg";

  // 2023.7
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2023_7 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                            "invoice",
                                                                                                            "2023.7");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2023_7 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                                "creditnote",
                                                                                                                "2023.7");

  // 2023.12
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2023_12 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                             "invoice",
                                                                                                             "2023.12");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2023_12 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                                 "creditnote",
                                                                                                                 "2023.12");

  // 2024.12
  public static final LocalDate VALID_PER_2024_12 = PDTFactory.createLocalDate (2025, Month.MARCH, 3);
  public static final OffsetDateTime VALID_PER_UTC_2014_12 = PDTFactory.createOffsetDateTimeUTC (VALID_PER_2024_12);
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2024_12 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                             "invoice",
                                                                                                             "2024.12");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2024_12 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                                 "creditnote",
                                                                                                                 "2024.12");

  // 2026.6
  public static final LocalDate VALID_PER_2026_6 = PDTFactory.createLocalDate (2026, Month.SEPTEMBER, 8);
  public static final OffsetDateTime VALID_PER_UTC_2026_6 = PDTFactory.createOffsetDateTimeUTC (VALID_PER_2026_6);
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2026_6 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                            "invoice",
                                                                                                            "2026.6");
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2026_6 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                                "creditnote",
                                                                                                                "2026.6");

  // 2026.12
  public static final LocalDate VALID_PER_2026_12 = PDTFactory.createLocalDate (2027, Month.MARCH, 7);
  public static final OffsetDateTime VALID_PER_UTC_2026_12 = PDTFactory.createOffsetDateTimeUTC (VALID_PER_2026_12);
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2026_12 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                             "invoice",
                                                                                                             "2026.12");
  public static final DVRCoordinate VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2026_12 = DVRHelper.createCoordinate (GROUP_ID_BIS_BILLING,
                                                                                                                 "creditnote",
                                                                                                                 "2026.12");

  // Order Balance
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_PEPPOL_SG_ORDER_BALANCE_1_0 = DVRHelper.createCoordinate (GROUP_ID_ORDER_BALANCE,
                                                                                                  "order-balance",
                                                                                                  "1.0");
  public static final DVRCoordinate VID_PEPPOL_SG_ORDER_BALANCE_1_0_2 = DVRHelper.createCoordinate (GROUP_ID_ORDER_BALANCE,
                                                                                                    "order-balance",
                                                                                                    "1.0.2");

  private PeppolValidationBisSG ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidationBisSG.class.getClassLoader ();
  }

  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final MapBasedNamespaceContext aNSCtxInvoice = PhiveRulesUBLHelper.createUBL21NSContext (EUBL21DocumentType.INVOICE.getRootElementNamespaceURI ());
    final MapBasedNamespaceContext aNSCtxCreditNote = PhiveRulesUBLHelper.createUBL21NSContext (EUBL21DocumentType.CREDIT_NOTE.getRootElementNamespaceURI ());
    final MapBasedNamespaceContext aNSCtxOrder = PhiveRulesUBLHelper.createUBL21NSContext (EUBL21DocumentType.ORDER.getRootElementNamespaceURI ());

    final String BASE_PATH = "external/schematron/peppol-sg/";

    // 2023.7
    {
      final IReadableResource BIS3_BILLING_SG_CEN_2023_07 = new ClassPathResource (BASE_PATH +
                                                                                   "2023.7/xslt/SG-Subset-CEN-EN16931-UBL.xslt",
                                                                                   _getCL ());
      final IReadableResource BIS3_BILLING_SG_PEPPOL_2023_07 = new ClassPathResource (BASE_PATH +
                                                                                      "2023.7/xslt/SG-Subset-PEPPOL-EN16931-UBL.xslt",
                                                                                      _getCL ());
      final IReadableResource BIS3_BILLING_SG_2023_07 = new ClassPathResource (BASE_PATH +
                                                                               "2023.7/xslt/SG-Billing3-UBL.xslt",
                                                                               _getCL ());
      final String sAkaVersionBilling = " (aka BIS 3.0.11)";

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2023_7)
                   .displayName ("SG Peppol BIS3 Invoice (UBL) 2023.7" + sAkaVersionBilling)
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2023_07, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2023_07, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2023_07, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2023_7)
                   .displayName ("SG Peppol BIS3 Credit Note (UBL) 2023.7" + sAkaVersionBilling)
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2023_07, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2023_07, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2023_07, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 2023.12
    {
      final IReadableResource BIS3_BILLING_SG_CEN_2023_12 = new ClassPathResource (BASE_PATH +
                                                                                   "2023.12/xslt/SG-Subset-CEN-EN16931-UBL.xslt",
                                                                                   _getCL ());
      final IReadableResource BIS3_BILLING_SG_PEPPOL_2023_12 = new ClassPathResource (BASE_PATH +
                                                                                      "2023.12/xslt/SG-Subset-PEPPOL-EN16931-UBL.xslt",
                                                                                      _getCL ());
      final IReadableResource BIS3_BILLING_SG_2023_12 = new ClassPathResource (BASE_PATH +
                                                                               "2023.12/xslt/SG-Billing3-UBL.xslt",
                                                                               _getCL ());
      final String sAkaVersionBilling = " (aka BIS 3.0.12)";

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2023_12)
                   .displayName ("SG Peppol BIS3 Invoice (UBL) 2023.12" + sAkaVersionBilling)
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2023_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2023_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2023_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2023_12)
                   .displayName ("SG Peppol BIS3 Credit Note (UBL) 2023.12" + sAkaVersionBilling)
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2023_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2023_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2023_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 2024.12
    {
      final IReadableResource BIS3_BILLING_SG_CEN_2024_12 = new ClassPathResource (BASE_PATH +
                                                                                   "2024.12/xslt/SG-Subset-CEN-EN16931-UBL.xslt",
                                                                                   _getCL ());
      final IReadableResource BIS3_BILLING_SG_PEPPOL_2024_12 = new ClassPathResource (BASE_PATH +
                                                                                      "2024.12/xslt/SG-Subset-PEPPOL-EN16931-UBL.xslt",
                                                                                      _getCL ());
      final IReadableResource BIS3_BILLING_SG_2024_12 = new ClassPathResource (BASE_PATH +
                                                                               "2024.12/xslt/SG-Billing3-UBL.xslt",
                                                                               _getCL ());
      final String sAkaVersionBilling = " (aka BIS 3.0.14)";

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2024_12)
                   .displayName ("SG Peppol BIS3 Invoice (UBL) 2024.12" + sAkaVersionBilling)
                   .deprecated ()
                   .validFrom (VALID_PER_UTC_2014_12)
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2024_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2024_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2024_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2024_12)
                   .displayName ("SG Peppol BIS3 Credit Note (UBL) 2024.12" + sAkaVersionBilling)
                   .deprecated ()
                   .validFrom (VALID_PER_UTC_2014_12)
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2024_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2024_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2024_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 2026.6
    {
      final IReadableResource BIS3_BILLING_SG_CEN_2026_06 = new ClassPathResource (BASE_PATH +
                                                                                   "2026.6/xslt/SG-Subset-CEN-EN16931-UBL.xslt",
                                                                                   _getCL ());
      final IReadableResource BIS3_BILLING_SG_PEPPOL_2026_06 = new ClassPathResource (BASE_PATH +
                                                                                      "2026.6/xslt/SG-Subset-PEPPOL-EN16931-UBL.xslt",
                                                                                      _getCL ());
      final IReadableResource BIS3_BILLING_SG_2026_06 = new ClassPathResource (BASE_PATH +
                                                                               "2026.6/xslt/SG-Billing3-UBL.xslt",
                                                                               _getCL ());
      final String sAkaVersionBilling = " (aka BIS 3.0.17)";

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2026_6)
                   .displayName ("SG Peppol BIS3 Invoice (UBL) 2026.6" + sAkaVersionBilling)
                   .notDeprecated ()
                   .validFrom (VALID_PER_UTC_2026_6)
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2026_06, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2026_06, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2026_06, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2026_6)
                   .displayName ("SG Peppol BIS3 Credit Note (UBL) 2026.6" + sAkaVersionBilling)
                   .notDeprecated ()
                   .validFrom (VALID_PER_UTC_2026_6)
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2026_06, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2026_06, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2026_06, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 2026.12
    {
      final IReadableResource BIS3_BILLING_SG_CEN_2026_12 = new ClassPathResource (BASE_PATH +
                                                                                   "2026.12/xslt/SG-Subset-CEN-EN16931-UBL.xslt",
                                                                                   _getCL ());
      final IReadableResource BIS3_BILLING_SG_PEPPOL_2026_12 = new ClassPathResource (BASE_PATH +
                                                                                      "2026.12/xslt/SG-Subset-PEPPOL-EN16931-UBL.xslt",
                                                                                      _getCL ());
      final IReadableResource BIS3_BILLING_SG_2026_12 = new ClassPathResource (BASE_PATH +
                                                                               "2026.12/xslt/SG-Billing3-UBL.xslt",
                                                                               _getCL ());
      final String sAkaVersionBilling = " (aka BIS 3.0.18)";

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_INVOICE_2026_12)
                   .displayName ("SG Peppol BIS3 Invoice (UBL) 2026.12" + sAkaVersionBilling)
                   .notDeprecated ()
                   .validFrom (VALID_PER_UTC_2026_12)
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2026_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2026_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2026_12, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_BIS3_SG_UBL_CREDIT_NOTE_2026_12)
                   .displayName ("SG Peppol BIS3 Credit Note (UBL) 2026.12" + sAkaVersionBilling)
                   .notDeprecated ()
                   .validFrom (VALID_PER_UTC_2026_12)
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_CEN_2026_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_PEPPOL_2026_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (BIS3_BILLING_SG_2026_12, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // Order Balance 1.0
    {
      VesXmlBuilder.builder ()
                   .vesID (VID_PEPPOL_SG_ORDER_BALANCE_1_0)
                   .displayName ("SG Peppol Order Balance 1.0")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllOrderXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH +
                                                                                        "ob-1.0/xslt/SGBIS-TOB.xslt",
                                                                                        _getCL ()), aNSCtxOrder,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // Order Balance 1.0.2
    {
      VesXmlBuilder.builder ()
                   .vesID (VID_PEPPOL_SG_ORDER_BALANCE_1_0_2)
                   .displayName ("SG Peppol Order Balance 1.0.2")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllOrderXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH +
                                                                                        "ob-1.0.2/xslt/SGBIS-TOB.xslt",
                                                                                        _getCL ()), aNSCtxOrder,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }
  }
}
