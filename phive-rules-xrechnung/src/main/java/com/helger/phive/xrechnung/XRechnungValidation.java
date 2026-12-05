/*
 * Copyright (C) 2019-2026 Philip Helger (www.helger.com)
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
package com.helger.phive.xrechnung;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.CommonsHashMap;
import com.helger.collection.commons.ICommonsList;
import com.helger.collection.commons.ICommonsMap;
import com.helger.diagnostics.error.level.EErrorLevel;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.en16931.EN16931Validation;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesCIIHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.schematron.CustomErrorDetails;
import com.helger.phive.xml.source.IValidationSourceXML;

/**
 * Generic XRechnung validation configuration. It is based on the EN16931 validation artefacts.
 *
 * @author Philip Helger
 */
@Immutable
public final class XRechnungValidation
{
  public static final String GROUP_ID = "de.xrechnung";
  public static final String GROUP_ID_EXT = GROUP_ID + ".extension";

  // Valid from 1.7.20219- 31.12.2019
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_120 = DVRHelper.createCoordinate (GROUP_ID, "cii", "1.2.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_120 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.2.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_120 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.2.0");

  // Valid from 1.1.2020 - 30.6.2020
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_121 = DVRHelper.createCoordinate (GROUP_ID, "cii", "1.2.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_121 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.2.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_121 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.2.1");

  // Valid from 1.7.2020 - 31.12.2020
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_122 = DVRHelper.createCoordinate (GROUP_ID, "cii", "1.2.2");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_122 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "1.2.2");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_122 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "1.2.2");

  // Valid from 01.01.2021 - 30.06.2021
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_200 = DVRHelper.createCoordinate (GROUP_ID, "cii", "2.0.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_200 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "2.0.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_200 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "2.0.0");

  // Valid from 01.07.2021 - 31.01.2022
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_201 = DVRHelper.createCoordinate (GROUP_ID, "cii", "2.0.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_201 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "2.0.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_201 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "2.0.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_UBL_INVOICE_201 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                          "ubl-invoice",
                                                                                                          "2.0.1");

  // Valid from 01.02.2022 - 31.07.2022
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_211 = DVRHelper.createCoordinate (GROUP_ID, "cii", "2.1.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_211 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "2.1.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_211 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "2.1.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_UBL_INVOICE_211 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                          "ubl-invoice",
                                                                                                          "2.1.1");

  // Valid from 01.08.2022 - 31.07.2023
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_220 = DVRHelper.createCoordinate (GROUP_ID, "cii", "2.2.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_CII_220 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                  "cii",
                                                                                                  "2.2.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_220 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "2.2.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_220 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "2.2.0");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_UBL_INVOICE_220 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                          "ubl-invoice",
                                                                                                          "2.2.0");

  // Valid from 01.08.2023 - 31.01.2024
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_CII_231 = DVRHelper.createCoordinate (GROUP_ID, "cii", "2.3.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_CII_231 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                  "cii",
                                                                                                  "2.3.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_231 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "2.3.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_231 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "2.3.1");
  @Deprecated
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_UBL_INVOICE_231 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                          "ubl-invoice",
                                                                                                          "2.3.1");

  // Valid from 01.02.2024
  public static final DVRCoordinate VID_XRECHNUNG_CII_300 = DVRHelper.createCoordinate (GROUP_ID, "cii", "3.0.0");
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_CII_300 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                  "cii",
                                                                                                  "3.0.0");
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_300 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "3.0.0");
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_300 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "3.0.0");
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_UBL_INVOICE_300 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                          "ubl-invoice",
                                                                                                          "3.0.0");

  // Valid from 01.02.2024
  public static final DVRCoordinate VID_XRECHNUNG_CII_301 = DVRHelper.createCoordinate (GROUP_ID, "cii", "3.0.1");
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_CII_301 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                  "cii",
                                                                                                  "3.0.1");
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_301 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "3.0.1");
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_301 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "3.0.1");
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_UBL_INVOICE_301 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                          "ubl-invoice",
                                                                                                          "3.0.1");

  // Valid from 01.02.2024
  public static final DVRCoordinate VID_XRECHNUNG_CII_302 = DVRHelper.createCoordinate (GROUP_ID, "cii", "3.0.2");
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_CII_302 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                  "cii",
                                                                                                  "3.0.2");
  public static final DVRCoordinate VID_XRECHNUNG_UBL_CREDITNOTE_302 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                   "ubl-creditnote",
                                                                                                   "3.0.2");
  public static final DVRCoordinate VID_XRECHNUNG_UBL_INVOICE_302 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-invoice",
                                                                                                "3.0.2");
  public static final DVRCoordinate VID_XRECHNUNG_EXTENSION_UBL_INVOICE_302 = DVRHelper.createCoordinate (GROUP_ID_EXT,
                                                                                                          "ubl-invoice",
                                                                                                          "3.0.2");

  private XRechnungValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return XRechnungValidation.class.getClassLoader ();
  }

  /**
   * @return A list of all prerequisite validation execution set coordinates that must already be
   *         registered before {@link #initXRechnung(IValidationExecutorSetRegistry)} is called.
   *         Shares the same data basis as the initialization method. Never <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <DVRCoordinate> getAllPrerequisites ()
  {
    return new CommonsArrayList <> (EN16931Validation.VID_CII_110,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_110,
                                    EN16931Validation.VID_UBL_INVOICE_110,
                                    EN16931Validation.VID_CII_121,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_121,
                                    EN16931Validation.VID_UBL_INVOICE_121,
                                    EN16931Validation.VID_CII_130,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_130,
                                    EN16931Validation.VID_UBL_INVOICE_130,
                                    EN16931Validation.VID_CII_132,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_132,
                                    EN16931Validation.VID_UBL_INVOICE_132,
                                    EN16931Validation.VID_CII_133,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_133,
                                    EN16931Validation.VID_UBL_INVOICE_133,
                                    EN16931Validation.VID_CII_136A,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_136A,
                                    EN16931Validation.VID_UBL_INVOICE_136A,
                                    EN16931Validation.VID_CII_137,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_137,
                                    EN16931Validation.VID_UBL_INVOICE_137,
                                    EN16931Validation.VID_CII_139,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_139,
                                    EN16931Validation.VID_UBL_INVOICE_139,
                                    EN16931Validation.VID_CII_1310,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_1310,
                                    EN16931Validation.VID_UBL_INVOICE_1310,
                                    EN16931Validation.VID_CII_1311,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_1311,
                                    EN16931Validation.VID_UBL_INVOICE_1311,
                                    EN16931Validation.VID_CII_1316,
                                    EN16931Validation.VID_UBL_CREDIT_NOTE_1316,
                                    EN16931Validation.VID_UBL_INVOICE_1316);
  }

  /**
   * Register all standard XRechnung validation execution sets to the provided registry. Make sure
   * to register the EN16931 artefacts before you register this one.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  public static void initXRechnung (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_1_0 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_110);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_1_0 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      EN16931Validation.VID_UBL_CREDIT_NOTE_110);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_1_0 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_INVOICE_110);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_2_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_121);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_2_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      EN16931Validation.VID_UBL_CREDIT_NOTE_121);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_2_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_INVOICE_121);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_0 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_130);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_0 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      EN16931Validation.VID_UBL_CREDIT_NOTE_130);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_0 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_INVOICE_130);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_2 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_132);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_2 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      EN16931Validation.VID_UBL_CREDIT_NOTE_132);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_2 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_INVOICE_132);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_3 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_133);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_3 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      EN16931Validation.VID_UBL_CREDIT_NOTE_133);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_3 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_INVOICE_133);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_6a = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_CII_136A);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_6a = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_CREDIT_NOTE_136A);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_6a = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_UBL_INVOICE_136A);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_7 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_137);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_7 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      EN16931Validation.VID_UBL_CREDIT_NOTE_137);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_7 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_INVOICE_137);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_9 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_139);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_9 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                      EN16931Validation.VID_UBL_CREDIT_NOTE_139);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_9 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_INVOICE_139);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_10 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_CII_1310);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_10 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_CREDIT_NOTE_1310);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_10 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_UBL_INVOICE_1310);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_11 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_CII_1311);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_11 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_CREDIT_NOTE_1311);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_11 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_UBL_INVOICE_1311);

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_16 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_CII_1316);
    final IValidationExecutorSet <IValidationSourceXML> aVESCN_1_3_16 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_UBL_CREDIT_NOTE_1316);
    final IValidationExecutorSet <IValidationSourceXML> aVESInv_1_3_16 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                        EN16931Validation.VID_UBL_INVOICE_1316);

    final String sPrefix = "/external/schematron/";

    // Just new Schematrons on top
    // v1.2.0 (based on rule release 1.1.0)
    {
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_CII_120)
                   .displayNamePrefix ("XRechnung CII ")
                   .deprecated ()
                   .basedOn (aVESCII_1_1_0)
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                  "1.2.0/XRechnung-CII-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_120)
                   .displayNamePrefix ("XRechnung UBL Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_1_0)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "1.2.0/XRechnung-UBL-validation-CreditNote.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_INVOICE_120)
                   .displayNamePrefix ("XRechnung UBL Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_1_0)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "1.2.0/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // v1.2.1 (based on rule release 1.2.1)
    {
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_CII_121)
                   .displayNamePrefix ("XRechnung CII ")
                   .deprecated ()
                   .basedOn (aVESCII_1_2_1)
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                  "1.2.1/XRechnung-CII-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_121)
                   .displayNamePrefix ("XRechnung UBL Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_2_1)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "1.2.1/XRechnung-UBL-validation-CreditNote.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_INVOICE_121)
                   .displayNamePrefix ("XRechnung UBL Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_2_1)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "1.2.1/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // v1.2.2 (based on rule release 1.3.0)
    {
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_CII_122)
                   .displayNamePrefix ("XRechnung CII ")
                   .deprecated ()
                   .basedOn (aVESCII_1_3_0)
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                  "1.2.2/XRechnung-CII-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_122)
                   .displayNamePrefix ("XRechnung UBL Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_3_0)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "1.2.2/XRechnung-UBL-validation-CreditNote.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_INVOICE_122)
                   .displayNamePrefix ("XRechnung UBL Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_3_0)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "1.2.2/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // v2.0.0 (based on rule release 1.4.0)
    {
      final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
      aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
      aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
      aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));
      aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.INFO));

      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_CII_200)
                   .displayNamePrefix ("XRechnung CII ")
                   .deprecated ()
                   .basedOn (aVESCII_1_3_2, aCustomErrorLevels)
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                  "2.0.0/XRechnung-CII-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_200)
                   .displayNamePrefix ("XRechnung UBL Credit Note ")
                   .deprecated ()
                   .basedOn (aVESCN_1_3_2, aCustomErrorLevels)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "2.0.0/XRechnung-UBL-validation-CreditNote.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);

      VesXmlBuilder.builder ()
                   .vesID (VID_XRECHNUNG_UBL_INVOICE_200)
                   .displayNamePrefix ("XRechnung UBL Invoice ")
                   .deprecated ()
                   .basedOn (aVESInv_1_3_2, aCustomErrorLevels)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                "2.0.0/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // v2.0.1 (based on rule release 1.5.0)
    {
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_CII_201)
                     .displayNamePrefix ("XRechnung CII ")
                     .deprecated ()
                     .basedOn (aVESCII_1_3_3, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "2.0.1/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_201)
                     .displayNamePrefix ("XRechnung UBL Credit Note ")
                     .deprecated ()
                     .basedOn (aVESCN_1_3_3, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.0.1/XRechnung-UBL-validation-CreditNote.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_INVOICE_201)
                     .displayNamePrefix ("XRechnung UBL Invoice ")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_3, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.0.1/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));
        // added PH
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_UBL_INVOICE_201)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_EXTENSION_UBL_INVOICE_201.getVersionString () +
                                   " Extension")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_3, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.0.1/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
    }

    // v2.1.1 (based on rule release 1.6.0)
    // Based on the EN16931 rules in this fork:
    // https://github.com/phax/eInvoicing-EN16931/releases/tag/validation-1.3.6a
    {
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_CII_211)
                     .displayNamePrefix ("XRechnung CII ")
                     .deprecated ()
                     .basedOn (aVESCII_1_3_6a, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "2.1.1/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_211)
                     .displayNamePrefix ("XRechnung UBL Credit Note ")
                     .deprecated ()
                     .basedOn (aVESCN_1_3_6a, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.1.1/XRechnung-UBL-validation-CreditNote.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_INVOICE_211)
                     .displayNamePrefix ("XRechnung UBL Invoice ")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_6a, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.1.1/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_UBL_INVOICE_211)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_EXTENSION_UBL_INVOICE_211.getVersionString () +
                                   " Extension")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_6a, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.1.1/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                     .registerInto (aRegistry);
      }
    }

    // v2.2.0 (based on rule release 1.7.1)
    // Uses CEN release 1.3.7
    {
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_CII_220)
                     .displayNamePrefix ("XRechnung CII ")
                     .deprecated ()
                     .basedOn (aVESCII_1_3_7, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "2.2.0/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_CII_220)
                     .displayName ("XRechnung CII " +
                                   VID_XRECHNUNG_EXTENSION_CII_220.getVersionString () +
                                   " Extension")
                     .deprecated ()
                     .basedOn (aVESCII_1_3_7, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "2.2.0/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_220)
                     .displayNamePrefix ("XRechnung UBL Credit Note ")
                     .deprecated ()
                     .basedOn (aVESCN_1_3_7, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.2.0/XRechnung-UBL-validation-CreditNote.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_INVOICE_220)
                     .displayNamePrefix ("XRechnung UBL Invoice ")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_7, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.2.0/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-01", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_UBL_INVOICE_220)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_EXTENSION_UBL_INVOICE_220.getVersionString () +
                                   " Extension")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_7, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.2.0/XRechnung-UBL-validation-Invoice.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                     .registerInto (aRegistry);
      }
    }

    // v2.3.1 (based on rule release 1.8.1)
    // Uses CEN rules 1.3.9
    {
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_CII_231)
                     .displayNamePrefix ("XRechnung CII ")
                     .deprecated ()
                     .basedOn (aVESCII_1_3_9, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "2.3.1/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_CII_231)
                     .displayName ("XRechnung CII " + VID_XRECHNUNG_EXTENSION_CII_231.getVersionString () + "Extension")
                     .deprecated ()
                     .basedOn (aVESCII_1_3_9, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "2.3.1/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_231)
                     .displayNamePrefix ("XRechnung UBL Credit Note ")
                     .deprecated ()
                     .basedOn (aVESCN_1_3_9, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.3.1/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_INVOICE_231)
                     .displayNamePrefix ("XRechnung UBL Invoice ")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_9, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.3.1/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CO-16", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("UBL-CR-470", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_UBL_INVOICE_231)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_EXTENSION_UBL_INVOICE_231.getVersionString () +
                                   " Extension")
                     .deprecated ()
                     .basedOn (aVESInv_1_3_9, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "2.3.1/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
    }

    // v3.0.0 (based on rule release 2.0.0)
    // Uses CEN rules 1.3.10
    {
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("CII-SR-453", CustomErrorDetails.of (EErrorLevel.ERROR));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_CII_300)
                     .displayNamePrefix ("XRechnung CII ")
                     .notDeprecated ()
                     .basedOn (aVESCII_1_3_10, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "3.0.0/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("CII-SR-453", CustomErrorDetails.of (EErrorLevel.ERROR));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_CII_300)
                     .displayName ("XRechnung CII " +
                                   VID_XRECHNUNG_EXTENSION_CII_300.getVersionString () +
                                   " Extension")
                     .notDeprecated ()
                     .basedOn (aVESCII_1_3_10, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "3.0.0/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_300)
                     .displayNamePrefix ("XRechnung UBL Credit Note ")
                     .notDeprecated ()
                     .basedOn (aVESCN_1_3_10, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.0/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_INVOICE_300)
                     .displayNamePrefix ("XRechnung UBL Invoice ")
                     .notDeprecated ()
                     .basedOn (aVESInv_1_3_10, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.0/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CO-16", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("UBL-CR-470", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_UBL_INVOICE_300)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_EXTENSION_UBL_INVOICE_300.getVersionString () +
                                   " Extension")
                     .notDeprecated ()
                     .basedOn (aVESInv_1_3_10, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.0/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
    }

    // v3.0.1 (based on rule release 2.0.2)
    // Uses CEN rules 1.3.11
    {
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("CII-SR-452", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-453", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-454", CustomErrorDetails.of (EErrorLevel.ERROR));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_CII_301)
                     .displayNamePrefix ("XRechnung CII ")
                     .notDeprecated ()
                     .basedOn (aVESCII_1_3_11, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "3.0.1/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("CII-SR-452", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-453", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-454", CustomErrorDetails.of (EErrorLevel.ERROR));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_CII_301)
                     .displayName ("XRechnung CII " +
                                   VID_XRECHNUNG_EXTENSION_CII_301.getVersionString () +
                                   " Extension")
                     .notDeprecated ()
                     .basedOn (aVESCII_1_3_11, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "3.0.1/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_301)
                     .displayNamePrefix ("XRechnung UBL Credit Note ")
                     .notDeprecated ()
                     .basedOn (aVESCN_1_3_11, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.1/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_INVOICE_301)
                     .displayNamePrefix ("XRechnung UBL Invoice ")
                     .notDeprecated ()
                     .basedOn (aVESInv_1_3_11, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.1/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CO-16", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("UBL-CR-470", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_UBL_INVOICE_301)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_EXTENSION_UBL_INVOICE_301.getVersionString () +
                                   " Extension")
                     .notDeprecated ()
                     .basedOn (aVESInv_1_3_11, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.1/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
    }

    // v3.0.2 (based on rule release 2.6.0)
    // Uses CEN rules 1.3.16
    {
      final String sAkaVersion = " (rules v2.6.0)";

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("CII-SR-452", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-453", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-454", CustomErrorDetails.of (EErrorLevel.ERROR));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_CII_302)
                     .displayName ("XRechnung CII " + VID_XRECHNUNG_CII_302.getVersionString () + sAkaVersion)
                     .notDeprecated ()
                     .basedOn (aVESCII_1_3_16, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "3.0.2/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("CII-SR-452", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-453", CustomErrorDetails.of (EErrorLevel.ERROR));
        aCustomErrorLevels.put ("CII-SR-454", CustomErrorDetails.of (EErrorLevel.ERROR));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_CII_302)
                     .displayName ("XRechnung CII " +
                                   VID_XRECHNUNG_EXTENSION_CII_302.getVersionString () +
                                   " Extension" +
                                   sAkaVersion)
                     .notDeprecated ()
                     .basedOn (aVESCII_1_3_16, aCustomErrorLevels)
                     .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource (sPrefix +
                                                                                                    "3.0.2/XRechnung-CII-validation.xslt",
                                                                                                    _getCL ()),
                                                                             PhiveRulesXsltProcessor.PHOXTROT,
                                                                             null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_CREDITNOTE_302)
                     .displayName ("XRechnung UBL Credit Note " +
                                   VID_XRECHNUNG_UBL_CREDITNOTE_302.getVersionString () +
                                   sAkaVersion)
                     .notDeprecated ()
                     .basedOn (aVESCN_1_3_16, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.2/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }

      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.WARN));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_UBL_INVOICE_302)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_UBL_INVOICE_302.getVersionString () +
                                   sAkaVersion)
                     .notDeprecated ()
                     .basedOn (aVESInv_1_3_16, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.2/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
      {
        final ICommonsMap <String, CustomErrorDetails> aCustomErrorLevels = new CommonsHashMap <> ();
        aCustomErrorLevels.put ("BR-CL-21", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-23", CustomErrorDetails.of (EErrorLevel.WARN));
        aCustomErrorLevels.put ("BR-CL-24", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-10", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-11", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-25", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CL-26", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("BR-CO-16", CustomErrorDetails.of (EErrorLevel.INFO));
        aCustomErrorLevels.put ("UBL-CR-470", CustomErrorDetails.of (EErrorLevel.INFO));

        VesXmlBuilder.builder ()
                     .vesID (VID_XRECHNUNG_EXTENSION_UBL_INVOICE_302)
                     .displayName ("XRechnung UBL Invoice " +
                                   VID_XRECHNUNG_EXTENSION_UBL_INVOICE_302.getVersionString () +
                                   " Extension" +
                                   sAkaVersion)
                     .notDeprecated ()
                     .basedOn (aVESInv_1_3_16, aCustomErrorLevels)
                     .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix +
                                                                                                  "3.0.2/XRechnung-UBL-validation.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                     .registerInto (aRegistry);
      }
    }
  }
}
