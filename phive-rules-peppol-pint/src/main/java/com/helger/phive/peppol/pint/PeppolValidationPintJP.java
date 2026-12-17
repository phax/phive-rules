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
import com.helger.ubl21.EUBL21DocumentType;
import com.helger.ubl21.UBL21Marshaller;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Peppol Japan validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class PeppolValidationPintJP
{
  public static final String GROUP_ID = "org.peppol.pint.jp";

  // 0.1.2 (typo in group ID)
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_012 = DVRHelper.createCoordinate ("org.peppol.jp.pint",
                                                                                                     "invoice",
                                                                                                     "0.1.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_012 = DVRHelper.createCoordinate ("org.peppol.jp.pint",
                                                                                                         "credit-note",
                                                                                                         "0.1.2");

  // 1.0.2
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_1_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoice",
                                                                                                       "1.0.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "credit-note",
                                                                                                           "1.0.2");

  // 1.0.3
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_1_0_3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoice",
                                                                                                       "1.0.3");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_0_3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "credit-note",
                                                                                                           "1.0.3");

  // 1.1.0
  public static final LocalDate V1_1_0_VALID_PER = PDTFactory.createLocalDate (2025, Month.MARCH, 10);
  public static final OffsetDateTime V1_1_0_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_1_0_VALID_PER);
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoice",
                                                                                                       "1.1.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "credit-note",
                                                                                                           "1.1.0");

  // 1.1.1
  public static final LocalDate V1_1_1_VALID_PER = PDTFactory.createLocalDate (2025, Month.SEPTEMBER, 25);
  public static final OffsetDateTime V1_1_1_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_1_1_VALID_PER);
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoice",
                                                                                                       "1.1.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "credit-note",
                                                                                                           "1.1.1");
  // 1.1.2 - 09.03.2026
  public static final LocalDate V1_1_2_VALID_PER = PDTFactory.createLocalDate (2026, Month.MARCH, 9);
  public static final OffsetDateTime V1_1_2_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_1_2_VALID_PER);
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoice",
                                                                                                       "1.1.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "credit-note",
                                                                                                           "1.1.2");

  // 1.1.3 - 18.05.2026
  public static final LocalDate V1_1_3_VALID_PER = PDTFactory.createLocalDate (2026, Month.MAY, 18);
  public static final OffsetDateTime V1_1_3_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (V1_1_3_VALID_PER);
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoice",
                                                                                                       "1.1.3");
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "credit-note",
                                                                                                           "1.1.3");

  // 1.2.0 - released 14.12.2026, no mandatory date published
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_INVOICE_1_2_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoice",
                                                                                                       "1.2.0");
  public static final DVRCoordinate VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_2_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "credit-note",
                                                                                                           "1.2.0");

  private PeppolValidationPintJP ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidationPintJP.class.getClassLoader ();
  }

  @SuppressWarnings ("deprecation")
  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_0_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       PeppolValidationPintBase.VID_OPENPEPPOL_PINT_INVOICE_1_0_1);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_0_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      PeppolValidationPintBase.VID_OPENPEPPOL_PINT_CREDIT_NOTE_1_0_1);

    final MapBasedNamespaceContext aNSCtxInvoice = PhiveRulesUBLHelper.createUBL21NSContext (EUBL21DocumentType.INVOICE.getRootElementNamespaceURI ());
    final MapBasedNamespaceContext aNSCtxCreditNote = PhiveRulesUBLHelper.createUBL21NSContext (EUBL21DocumentType.CREDIT_NOTE.getRootElementNamespaceURI ());

    final String BASE_PATH = "external/schematron/pint-jp/";

    // 0.1.2
    {
      final ClassPathResource aCPR1 = new ClassPathResource (BASE_PATH +
                                                             "0.1.2/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                             _getCL ());
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "0.1.2/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_012)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_012)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.0.2
    {
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "1.0.2/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_1_0_2)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .deprecated ()
                   .basedOn (aVESInv_1_0_1)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_0_2)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .deprecated ()
                   .basedOn (aVESCN_1_0_1)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.0.3
    {
      final ClassPathResource aCPR1 = new ClassPathResource (BASE_PATH +
                                                             "1.0.3/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                             _getCL ());
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "1.0.3/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_1_0_3)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .deprecated ()
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_0_3)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .deprecated ()
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.0
    {
      final ClassPathResource aCPR1 = new ClassPathResource (BASE_PATH +
                                                             "1.1.0/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                             _getCL ());
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "1.1.0/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_0)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .deprecated ()
                   .validFrom (V1_1_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_0)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .deprecated ()
                   .validFrom (V1_1_0_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.1
    {
      final ClassPathResource aCPR1 = new ClassPathResource (BASE_PATH +
                                                             "1.1.1/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                             _getCL ());
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "1.1.1/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_1)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .deprecated ()
                   .validFrom (V1_1_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_1)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .deprecated ()
                   .validFrom (V1_1_1_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.2
    {
      final ClassPathResource aCPR1 = new ClassPathResource (BASE_PATH +
                                                             "1.1.2/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                             _getCL ());
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "1.1.2/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_2)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .deprecated ()
                   .validFrom (V1_1_2_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_2)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .deprecated ()
                   .validFrom (V1_1_2_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.1.3
    {
      final ClassPathResource aCPR1 = new ClassPathResource (BASE_PATH +
                                                             "1.1.3/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                             _getCL ());
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "1.1.3/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_1_1_3)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .notDeprecated ()
                   .validFrom (V1_1_3_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_1_3)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .notDeprecated ()
                   .validFrom (V1_1_3_VALID_PER_UTC)
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // 1.2.0
    {
      final ClassPathResource aCPR1 = new ClassPathResource (BASE_PATH +
                                                             "1.2.0/xslt/PINT-UBL-validation-preprocessed.xslt",
                                                             _getCL ());
      final ClassPathResource aCPR2 = new ClassPathResource (BASE_PATH +
                                                             "1.2.0/xslt/PINT-jurisdiction-aligned-rules.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_INVOICE_1_2_0)
                   .displayNamePrefix ("Peppol PINT Japan Invoice (UBL) ")
                   .notDeprecated ()
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxInvoice,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_JP_PINT_CREDIT_NOTE_1_2_0)
                   .displayNamePrefix ("Peppol PINT Japan Credit Note (UBL) ")
                   .notDeprecated ()
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR1, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (aCPR2, aNSCtxCreditNote,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }
  }
}
