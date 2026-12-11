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
package com.helger.phive.peppol.pint;

import java.time.LocalDate;
import java.time.Month;
import java.time.OffsetDateTime;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.datetime.helper.PDTFactory;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.ubl21.UBL21Marshaller;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Peppol Malaysia validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class PeppolValidationPintMY
{
  public static final String GROUP_ID = "org.peppol.pint.my";

  // 1.0.0
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_0_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "invoice",
                                                                                                           "1.0.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_0_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                               "creditnote",
                                                                                                               "1.0.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_0_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                        "invoice-self-billing",
                                                                                                                        "1.0.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_0_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                            "creditnote-self-billing",
                                                                                                                            "1.0.0");

  // 1.1.0
  public static final LocalDate V1_1_0_VALID_PER = PDTFactory.createLocalDate (2025, Month.MARCH, 10);
  public static final OffsetDateTime V1_1_0_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_1_0_VALID_PER);
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_1_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "invoice",
                                                                                                           "1.1.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_1_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                               "creditnote",
                                                                                                               "1.1.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_1_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                        "invoice-self-billing",
                                                                                                                        "1.1.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_1_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                            "creditnote-self-billing",
                                                                                                                            "1.1.0");

  // 1.2.1
  public static final LocalDate V1_2_1_VALID_PER = PDTFactory.createLocalDate (2025, Month.SEPTEMBER, 25);
  public static final OffsetDateTime V1_2_1_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_2_1_VALID_PER);
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_2_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "invoice",
                                                                                                           "1.2.1");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_2_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                               "creditnote",
                                                                                                               "1.2.1");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_2_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                        "invoice-self-billing",
                                                                                                                        "1.2.1");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_2_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                            "creditnote-self-billing",
                                                                                                                            "1.2.1");

  // 1.3.0
  public static final LocalDate V1_3_0_VALID_PER = PDTFactory.createLocalDate (2026, Month.MARCH, 9);
  public static final OffsetDateTime V1_3_0_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_3_0_VALID_PER);
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_3_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "invoice",
                                                                                                           "1.3.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_3_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                               "creditnote",
                                                                                                               "1.3.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_3_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                        "invoice-self-billing",
                                                                                                                        "1.3.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_3_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                            "creditnote-self-billing",
                                                                                                                            "1.3.0");

  // 1.3.1
  public static final LocalDate V1_3_1_VALID_PER = PDTFactory.createLocalDate (2026, Month.JUNE, 5);
  public static final OffsetDateTime V1_3_1_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_3_1_VALID_PER);
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_3_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "invoice",
                                                                                                           "1.3.1");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_3_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                               "creditnote",
                                                                                                               "1.3.1");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_3_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                        "invoice-self-billing",
                                                                                                                        "1.3.1");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_3_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                            "creditnote-self-billing",
                                                                                                                            "1.3.1");

  // 1.3.2 - published 2026-12-07, mandatory from 2027-03-08
  public static final LocalDate V1_3_2_VALID_PER = PDTFactory.createLocalDate (2027, Month.MARCH, 8);
  public static final OffsetDateTime V1_3_2_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_3_2_VALID_PER);
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_3_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "invoice",
                                                                                                           "1.3.2");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_3_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                               "creditnote",
                                                                                                               "1.3.2");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_3_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                        "invoice-self-billing",
                                                                                                                        "1.3.2");
  public static final DVRCoordinate VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_3_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                            "creditnote-self-billing",
                                                                                                                            "1.3.2");

  private PeppolValidationPintMY ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidationPintMY.class.getClassLoader ();
  }

  @SuppressWarnings ("deprecation")
  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_0_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       PeppolValidationPintBase.VID_OPENPEPPOL_PINT_INVOICE_1_0_1);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_0_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      PeppolValidationPintBase.VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_1);

    final MapBasedNamespaceContext aNSCtxInvoice = PhiveRulesUBLHelper.createUBL21NSContext (UBL21Marshaller.invoice ()
                                                                                                            .getRootElementNamespaceURI ());
    final MapBasedNamespaceContext aNSCtxCreditNote = PhiveRulesUBLHelper.createUBL21NSContext (UBL21Marshaller.creditNote ()
                                                                                                               .getRootElementNamespaceURI ());

    final String BASE_PATH = "external/schematron/pint-my/";

    // 1.0.0
    {
      final ClassPathResource aCPRBilling = new ClassPathResource (BASE_PATH +
                                                                   "1.0.0/xslt/billing/PINT-jurisdiction-aligned-rules.xslt",
                                                                   _getCL ());
      final ClassPathResource aCPRSelfBilling = new ClassPathResource (BASE_PATH +
                                                                       "1.0.0/xslt/selfbilling/PINT-jurisdiction-aligned-rules.xslt",
                                                                       _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_0_0)
                   .displayName ("Peppol PINT Malaysia Invoice (UBL) 1.0.0")
                   .deprecated ()
                   .basedOn (aVESInv_1_0_1)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_0_0)
                   .displayName ("Peppol PINT Malaysia Credit Note (UBL) 1.0.0")
                   .deprecated ()
                   .basedOn (aVESCN_1_0_1)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_0_0)
                   .displayName ("Peppol PINT Malaysia Invoice Self-Billing (UBL) 1.0.0")
                   .deprecated ()
                   .basedOn (aVESInv_1_0_1)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_0_0)
                   .displayName ("Peppol PINT Malaysia Credit Note Self-Billing (UBL) 1.0.0")
                   .deprecated ()
                   .basedOn (aVESCN_1_0_1)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.0
    {
      final ClassPathResource aCPRBillingBase = new ClassPathResource (BASE_PATH +
                                                                       "1.1.0/xslt/billing/PINT-UBL-validation-preprocessed.xslt",
                                                                       _getCL ());
      final ClassPathResource aCPRBilling = new ClassPathResource (BASE_PATH +
                                                                   "1.1.0/xslt/billing/PINT-jurisdiction-aligned-rules.xslt",
                                                                   _getCL ());

      final ClassPathResource aCPRSelfBillingBase = new ClassPathResource (BASE_PATH +
                                                                           "1.1.0/xslt/selfbilling/PINT-UBL-validation-preprocessed.xslt",
                                                                           _getCL ());
      final ClassPathResource aCPRSelfBilling = new ClassPathResource (BASE_PATH +
                                                                       "1.1.0/xslt/selfbilling/PINT-jurisdiction-aligned-rules.xslt",
                                                                       _getCL ());

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_1_0)
                   .displayName ("Peppol PINT Malaysia Invoice (UBL) 1.1.0")
                   .deprecated ()
                   .validFrom (V1_1_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_1_0)
                   .displayName ("Peppol PINT Malaysia Credit Note (UBL) 1.1.0")
                   .deprecated ()
                   .validFrom (V1_1_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_1_0)
                   .displayName ("Peppol PINT Malaysia Invoice Self-Billing (UBL) 1.1.0")
                   .deprecated ()
                   .validFrom (V1_1_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_1_0)
                   .displayName ("Peppol PINT Malaysia Credit Note Self-Billing (UBL) 1.1.0")
                   .deprecated ()
                   .validFrom (V1_1_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.2.1
    {
      final ClassPathResource aCPRBillingBase = new ClassPathResource (BASE_PATH +
                                                                       "1.2.1/xslt/billing/PINT-UBL-validation-preprocessed.xslt",
                                                                       _getCL ());
      final ClassPathResource aCPRBilling = new ClassPathResource (BASE_PATH +
                                                                   "1.2.1/xslt/billing/PINT-jurisdiction-aligned-rules.xslt",
                                                                   _getCL ());

      final ClassPathResource aCPRSelfBillingBase = new ClassPathResource (BASE_PATH +
                                                                           "1.2.1/xslt/selfbilling/PINT-UBL-validation-preprocessed.xslt",
                                                                           _getCL ());
      final ClassPathResource aCPRSelfBilling = new ClassPathResource (BASE_PATH +
                                                                       "1.2.1/xslt/selfbilling/PINT-jurisdiction-aligned-rules.xslt",
                                                                       _getCL ());

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_2_1)
                   .displayName ("Peppol PINT Malaysia Invoice (UBL) 1.2.1")
                   .notDeprecated ()
                   .validFrom (V1_2_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_2_1)
                   .displayName ("Peppol PINT Malaysia Credit Note (UBL) 1.2.1")
                   .notDeprecated ()
                   .validFrom (V1_2_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_2_1)
                   .displayName ("Peppol PINT Malaysia Invoice Self-Billing (UBL) 1.2.1")
                   .notDeprecated ()
                   .validFrom (V1_2_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_2_1)
                   .displayName ("Peppol PINT Malaysia Credit Note Self-Billing (UBL) 1.2.1")
                   .notDeprecated ()
                   .validFrom (V1_2_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.3.0
    {
      final ClassPathResource aCPRBillingBase = new ClassPathResource (BASE_PATH +
                                                                       "1.3.0/xslt/billing/PINT-UBL-validation-preprocessed.xslt",
                                                                       _getCL ());
      final ClassPathResource aCPRBilling = new ClassPathResource (BASE_PATH +
                                                                   "1.3.0/xslt/billing/PINT-jurisdiction-aligned-rules.xslt",
                                                                   _getCL ());

      final ClassPathResource aCPRSelfBillingBase = new ClassPathResource (BASE_PATH +
                                                                           "1.3.0/xslt/selfbilling/PINT-UBL-validation-preprocessed.xslt",
                                                                           _getCL ());
      final ClassPathResource aCPRSelfBilling = new ClassPathResource (BASE_PATH +
                                                                       "1.3.0/xslt/selfbilling/PINT-jurisdiction-aligned-rules.xslt",
                                                                       _getCL ());

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_3_0)
                   .displayName ("Peppol PINT Malaysia Invoice (UBL) 1.3.0")
                   .deprecated ()
                   .validFrom (V1_3_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_3_0)
                   .displayName ("Peppol PINT Malaysia Credit Note (UBL) 1.3.0")
                   .deprecated ()
                   .validFrom (V1_3_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_3_0)
                   .displayName ("Peppol PINT Malaysia Invoice Self-Billing (UBL) 1.3.0")
                   .deprecated ()
                   .validFrom (V1_3_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_3_0)
                   .displayName ("Peppol PINT Malaysia Credit Note Self-Billing (UBL) 1.3.0")
                   .deprecated ()
                   .validFrom (V1_3_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.3.1
    {
      final ClassPathResource aCPRBillingBase = new ClassPathResource (BASE_PATH +
                                                                       "1.3.1/xslt/billing/PINT-UBL-validation-preprocessed.xslt",
                                                                       _getCL ());
      final ClassPathResource aCPRBilling = new ClassPathResource (BASE_PATH +
                                                                   "1.3.1/xslt/billing/PINT-jurisdiction-aligned-rules.xslt",
                                                                   _getCL ());

      final ClassPathResource aCPRSelfBillingBase = new ClassPathResource (BASE_PATH +
                                                                           "1.3.1/xslt/selfbilling/PINT-UBL-validation-preprocessed.xslt",
                                                                           _getCL ());
      final ClassPathResource aCPRSelfBilling = new ClassPathResource (BASE_PATH +
                                                                       "1.3.1/xslt/selfbilling/PINT-jurisdiction-aligned-rules.xslt",
                                                                       _getCL ());

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_3_1)
                   .displayName ("Peppol PINT Malaysia Invoice (UBL) 1.3.1")
                   .notDeprecated ()
                   .validFrom (V1_3_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_3_1)
                   .displayName ("Peppol PINT Malaysia Credit Note (UBL) 1.3.1")
                   .notDeprecated ()
                   .validFrom (V1_3_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_3_1)
                   .displayName ("Peppol PINT Malaysia Invoice Self-Billing (UBL) 1.3.1")
                   .notDeprecated ()
                   .validFrom (V1_3_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_3_1)
                   .displayName ("Peppol PINT Malaysia Credit Note Self-Billing (UBL) 1.3.1")
                   .notDeprecated ()
                   .validFrom (V1_3_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.3.2
    {
      final ClassPathResource aCPRBillingBase = new ClassPathResource (BASE_PATH +
                                                                       "1.3.2/xslt/billing/PINT-UBL-validation-preprocessed.xslt",
                                                                       _getCL ());
      final ClassPathResource aCPRBilling = new ClassPathResource (BASE_PATH +
                                                                   "1.3.2/xslt/billing/PINT-jurisdiction-aligned-rules.xslt",
                                                                   _getCL ());

      final ClassPathResource aCPRSelfBillingBase = new ClassPathResource (BASE_PATH +
                                                                           "1.3.2/xslt/selfbilling/PINT-UBL-validation-preprocessed.xslt",
                                                                           _getCL ());
      final ClassPathResource aCPRSelfBilling = new ClassPathResource (BASE_PATH +
                                                                       "1.3.2/xslt/selfbilling/PINT-jurisdiction-aligned-rules.xslt",
                                                                       _getCL ());

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_1_3_2)
                   .displayName ("Peppol PINT Malaysia Invoice (UBL) 1.3.2")
                   .notDeprecated ()
                   .validFrom (V1_3_2_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_1_3_2)
                   .displayName ("Peppol PINT Malaysia Credit Note (UBL) 1.3.2")
                   .notDeprecated ()
                   .validFrom (V1_3_2_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_INVOICE_SELF_BILLING_1_3_2)
                   .displayName ("Peppol PINT Malaysia Invoice Self-Billing (UBL) 1.3.2")
                   .notDeprecated ()
                   .validFrom (V1_3_2_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_MY_PINT_UBL_CREDIT_NOTE_SELF_BILLING_1_3_2)
                   .displayName ("Peppol PINT Malaysia Credit Note Self-Billing (UBL) 1.3.2")
                   .notDeprecated ()
                   .validFrom (V1_3_2_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBillingBase, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPRSelfBilling, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }
  }
}
