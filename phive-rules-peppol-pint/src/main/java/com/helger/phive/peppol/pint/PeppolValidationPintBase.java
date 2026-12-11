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
 * Peppol PINT validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class PeppolValidationPintBase
{
  public static final String GROUP_ID = "org.peppol.pint";

  // 1.0.0
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_INVOICE_1_0_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "invoice",
                                                                                                    "1.0.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                        "credit-note",
                                                                                                        "1.0.0");

  // 1.0.1
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_INVOICE_1_0_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "invoice",
                                                                                                    "1.0.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                        "credit-note",
                                                                                                        "1.0.1");

  // 1.0.2
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_INVOICE_1_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "invoice",
                                                                                                    "1.0.2");
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                        "credit-note",
                                                                                                        "1.0.2");

  // 1.1.2 - from 2026-03-09
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_INVOICE_1_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "invoice",
                                                                                                    "1.1.2");
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                        "credit-note",
                                                                                                        "1.1.2");

  // 1.1.3 - from 2026-06-05
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_INVOICE_1_1_3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "invoice",
                                                                                                    "1.1.3");
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_1_3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                        "credit-note",
                                                                                                        "1.1.3");

  // 1.1.4 - published 2026-12-07, mandatory from 2027-03-08
  public static final LocalDate V1_1_4_VALID_PER = PDTFactory.createLocalDate (2027, Month.MARCH, 8);
  public static final OffsetDateTime V1_1_4_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_1_4_VALID_PER);
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_INVOICE_1_1_4 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "invoice",
                                                                                                    "1.1.4");
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_1_4 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                        "credit-note",
                                                                                                        "1.1.4");

  // PINT Self Billing 1.1.4 - published 2026-12-07, mandatory from 2027-03-08
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_INVOICE_SELF_BILLING_1_1_4 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                 "invoice-self-billing",
                                                                                                                 "1.1.4");
  public static final DVRCoordinate VID_OPENPEPPOL_PINT_CREDIT_NOTE_SELF_BILLING_1_1_4 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                                     "credit-note-self-billing",
                                                                                                                     "1.1.4");

  private PeppolValidationPintBase ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidationPintBase.class.getClassLoader ();
  }

  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final MapBasedNamespaceContext aNSCtxInvoice = PhiveRulesUBLHelper.createUBL21NSContext (UBL21Marshaller.invoice ()
                                                                                                            .getRootElementNamespaceURI ());
    final MapBasedNamespaceContext aNSCtxCreditNote = PhiveRulesUBLHelper.createUBL21NSContext (UBL21Marshaller.creditNote ()
                                                                                                               .getRootElementNamespaceURI ());

    final String BASE_PATH = "external/schematron/pint/";

    // 1.0.0 - 2023-07-07
    {
      final ClassPathResource aRes = new ClassPathResource (BASE_PATH +
                                                            "1.0.0/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                            _getCL ());

      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_INVOICE_1_0_0)
                   .displayNamePrefix ("OpenPeppol PINT Invoice (UBL) ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_0)
                   .displayNamePrefix ("OpenPeppol PINT Credit Note (UBL) ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.0.1 - November 2023
    {
      final ClassPathResource aRes = new ClassPathResource (BASE_PATH +
                                                            "1.0.1/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                            _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_INVOICE_1_0_1)
                   .displayNamePrefix ("OpenPeppol PINT Invoice (UBL) ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_1)
                   .displayNamePrefix ("OpenPeppol PINT Credit Note (UBL) ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.0.2 - May 2024
    {
      final ClassPathResource aResInvoice = new ClassPathResource (BASE_PATH +
                                                                   "1.0.2/xslt/PINT-UBL-validation-preprocessed-inv.xslt",
                                                                   _getCL ());
      final ClassPathResource aResCreditNote = new ClassPathResource (BASE_PATH +
                                                                      "1.0.2/xslt/PINT-UBL-validation-preprocessed-cn.xslt",
                                                                      _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_INVOICE_1_0_2)
                   .displayNamePrefix ("OpenPeppol PINT Invoice (UBL) ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aResInvoice, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_2)
                   .displayNamePrefix ("OpenPeppol PINT Credit Note (UBL) ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aResCreditNote, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.2 - November 2025
    {
      final ClassPathResource aRes = new ClassPathResource (BASE_PATH +
                                                            "1.1.2/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                            _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_INVOICE_1_1_2)
                   .displayNamePrefix ("OpenPeppol PINT Invoice (UBL) ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_1_2)
                   .displayNamePrefix ("OpenPeppol PINT Credit Note (UBL) ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.3 - June 2026
    {
      final ClassPathResource aRes = new ClassPathResource (BASE_PATH +
                                                            "1.1.3/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                            _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_INVOICE_1_1_3)
                   .displayNamePrefix ("OpenPeppol PINT Invoice (UBL) ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_1_3)
                   .displayNamePrefix ("OpenPeppol PINT Credit Note (UBL) ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.4 - December 2026
    {
      final ClassPathResource aRes = new ClassPathResource (BASE_PATH +
                                                            "1.1.4/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                            _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_INVOICE_1_1_4)
                   .displayNamePrefix ("OpenPeppol PINT Invoice (UBL) ")
                   .notDeprecated ()
                   .validFrom (V1_1_4_VALID_PER_UTC)
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_1_4)
                   .displayNamePrefix ("OpenPeppol PINT Credit Note (UBL) ")
                   .notDeprecated ()
                   .validFrom (V1_1_4_VALID_PER_UTC)
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // Self Billing 1.1.4 - December 2026
    {
      final ClassPathResource aRes = new ClassPathResource ("external/schematron/pint-sb/" +
                                                            "1.1.4/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                            _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_INVOICE_SELF_BILLING_1_1_4)
                   .displayNamePrefix ("OpenPeppol PINT Invoice Self-Billing (UBL) ")
                   .notDeprecated ()
                   .validFrom (V1_1_4_VALID_PER_UTC)
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_PINT_CREDIT_NOTE_SELF_BILLING_1_1_4)
                   .displayNamePrefix ("OpenPeppol PINT Credit Note Self-Billing (UBL) ")
                   .notDeprecated ()
                   .validFrom (V1_1_4_VALID_PER_UTC)
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aRes, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }
  }
}
