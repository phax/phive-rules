/*
 * Copyright (C) 2025-2026 Philip Helger (www.helger.com)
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
package com.helger.phive.eracun;

import java.time.Month;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.datetime.helper.PDTFactory;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.en16931.EN16931Validation;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.xsds.xmldsig.CXMLDSig;

/**
 * HR eRacun validation configuration
 *
 * @author Philip Helger
 * @since 4.1.1
 */
@Immutable
public final class HReRacunValidation
{
  public static final String GROUP_ID = "hr.gov.porezna.eracun";

  // Version 1.0.0
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_CREDITNOTE_100 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.0.0");
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_INVOICE_100 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.0.0");

  // Version 1.0.1
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_CREDITNOTE_101 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.0.1");
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_INVOICE_101 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.0.1");

  // Version 1.0.2
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_CREDITNOTE_102 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.0.2");
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_INVOICE_102 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.0.2");

  // Version 1.0.3
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_CREDITNOTE_103 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.0.3");
  @Deprecated
  public static final DVRCoordinate VID_HR_ERACUN_UBL_INVOICE_103 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.0.3");

  // Version 1.0.4
  public static final DVRCoordinate VID_HR_ERACUN_UBL_CREDITNOTE_104 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.0.4");
  public static final DVRCoordinate VID_HR_ERACUN_UBL_INVOICE_104 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.0.4");

  // Version 1.0.5
  public static final DVRCoordinate VID_HR_ERACUN_UBL_CREDITNOTE_105 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.0.5");
  public static final DVRCoordinate VID_HR_ERACUN_UBL_INVOICE_105 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.0.5");

  // eIzvjestavanje (e-reporting) XML Schema version 1.0
  public static final DVRCoordinate VID_HR_ERACUN_EIZVJESTAVANJE_10 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                  "eizvjestavanje",
                                                                                                  "1.0");

  private HReRacunValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return HReRacunValidation.class.getClassLoader ();
  }

  /**
   * @return A list of all prerequisite validation execution set coordinates that must already be
   *         registered before {@link #init(IValidationExecutorSetRegistry)} is called. Shares the
   *         same data basis as the initialization method. Never <code>null</code>.
   */
  @NonNull
  @ReturnsMutableCopy
  @SuppressWarnings ("deprecation")
  public static ICommonsList <DVRCoordinate> getAllPrerequisites ()
  {
    return new CommonsArrayList <> (EN16931Validation.VID_UBL_CREDIT_NOTE_1315, EN16931Validation.VID_UBL_INVOICE_1315);
  }

  /**
   * Register all standard HR eRacun validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_15 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_CREDIT_NOTE_1315);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_15 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_UBL_INVOICE_1315);

    // V1.0.0 referencing v1.3.15 of the EN rules
    {
      final ClassPathResource aXslt = new ClassPathResource ("/external/schematron/1.0.0/HR-CIUS-EXT-EN16931-UBL.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_CREDITNOTE_100)
                   .displayNamePrefix ("HR eRacun Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_INVOICE_100)
                   .displayNamePrefix ("HR eRacun Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // V1.0.1 referencing v1.3.15 of the EN rules
    {
      final ClassPathResource aXslt = new ClassPathResource ("/external/schematron/1.0.1/HR-CIUS-EXT-EN16931-UBL.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_CREDITNOTE_101)
                   .displayNamePrefix ("HR eRacun Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_INVOICE_101)
                   .displayNamePrefix ("HR eRacun Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // V1.0.2 referencing v1.3.15 of the EN rules
    {
      final ClassPathResource aXslt = new ClassPathResource ("/external/schematron/1.0.2/HR-CIUS-EXT-EN16931-UBL.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_CREDITNOTE_102)
                   .displayNamePrefix ("HR eRacun Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_INVOICE_102)
                   .displayNamePrefix ("HR eRacun Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // V1.0.3 referencing v1.3.15 of the EN rules
    {
      final ClassPathResource aXslt = new ClassPathResource ("/external/schematron/1.0.3/HR-CIUS-EXT-EN16931-UBL.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_CREDITNOTE_103)
                   .displayNamePrefix ("HR eRacun Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_INVOICE_103)
                   .displayNamePrefix ("HR eRacun Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // V1.0.4 referencing v1.3.15 of the EN rules
    {
      final ClassPathResource aXslt = new ClassPathResource ("/external/schematron/1.0.4/HR-CIUS-EXT-EN16931-UBL.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_CREDITNOTE_104)
                   .displayNamePrefix ("HR eRacun Credit Note ")
                   .notDeprecated ()
                   .basedOn (aVESCN_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_INVOICE_104)
                   .displayNamePrefix ("HR eRacun Invoice ")
                   .notDeprecated ()
                   .basedOn (aVESInv_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // V1.0.5 referencing v1.3.15 of the EN rules
    {
      // Mandatory use from 2027-01-01 00:00 CET
      final OffsetDateTime aValidFrom = PDTFactory.createLocalDate (2027, Month.JANUARY, 1)
                                                  .atStartOfDay ()
                                                  .atOffset (ZoneOffset.ofHours (1));
      final ClassPathResource aXslt = new ClassPathResource ("/external/schematron/1.0.5/HR-CIUS-EXT-EN16931-UBL.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_CREDITNOTE_105)
                   .displayNamePrefix ("HR eRacun Credit Note ")
                   .notDeprecated ()
                   .validFrom (aValidFrom)
                   .basedOn (aVESCN_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_UBL_INVOICE_105)
                   .displayNamePrefix ("HR eRacun Invoice ")
                   .notDeprecated ()
                   .validFrom (aValidFrom)
                   .basedOn (aVESInv_1_3_15)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // eIzvjestavanje V1.0 - XML Schema only, no Schematron and no EN 16931 base
    {
      VesXmlBuilder.builder ()
                   .vesID (VID_HR_ERACUN_EIZVJESTAVANJE_10)
                   .displayNamePrefix ("HR eIzvjestavanje ")
                   .notDeprecated ()
                   .addXSD (CXMLDSig.getXSDResource (),
                            new ClassPathResource ("/external/schemas/1.0/eIzvjestavanjeSchema.xsd", _getCL ()))
                   .registerInto (aRegistry);
    }
  }
}
