/*
 * Copyright (C) 2017-2026 Philip Helger (www.helger.com)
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
package com.helger.phive.en16931;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.cii.d16b.CCIID16B;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesCIIHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.ubl21.UBL21Marshaller;

/**
 * CEN/TC 434 - EN 16931 validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class EN16931Validation
{
  public static final String GROUP_ID = "eu.cen.en16931";

  private static final String VERSION_100 = "1.0.0";
  private static final String VERSION_110 = "1.1.0";
  private static final String VERSION_120 = "1.2.0";
  private static final String VERSION_121 = "1.2.1";
  private static final String VERSION_123 = "1.2.3";
  private static final String VERSION_130 = "1.3.0";
  private static final String VERSION_131 = "1.3.1";
  private static final String VERSION_132 = "1.3.2";
  private static final String VERSION_133 = "1.3.3";
  private static final String VERSION_134 = "1.3.4";
  private static final String VERSION_135 = "1.3.5";
  private static final String VERSION_136 = "1.3.6";
  // Special fork
  // https://github.com/phax/eInvoicing-EN16931/releases/tag/validation-1.3.6a
  private static final String VERSION_136A = "1.3.6.a";
  private static final String VERSION_137 = "1.3.7";
  private static final String VERSION_138 = "1.3.8";
  private static final String VERSION_139 = "1.3.9";
  private static final String VERSION_1310 = "1.3.10";
  private static final String VERSION_1311 = "1.3.11";
  private static final String VERSION_1312 = "1.3.12";
  private static final String VERSION_1313 = "1.3.13";
  private static final String VERSION_1314_1 = "1.3.14.1";
  private static final String VERSION_1314_2 = "1.3.14.2";
  private static final String VERSION_1315 = "1.3.15";
  private static final String VERSION_1316 = "1.3.16";
  private static final String VERSION_1317 = "1.3.17";
  private static final String VERSION_1317_1 = "1.3.17.1";

  // CII
  @Deprecated
  public static final DVRCoordinate VID_CII_100 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_100);
  @Deprecated
  public static final DVRCoordinate VID_CII_110 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_110);
  @Deprecated
  public static final DVRCoordinate VID_CII_120 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_120);
  @Deprecated
  public static final DVRCoordinate VID_CII_121 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_121);
  @Deprecated
  public static final DVRCoordinate VID_CII_123 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_123);
  @Deprecated
  public static final DVRCoordinate VID_CII_130 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_130);
  @Deprecated
  public static final DVRCoordinate VID_CII_131 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_131);
  @Deprecated
  public static final DVRCoordinate VID_CII_132 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_132);
  @Deprecated
  public static final DVRCoordinate VID_CII_133 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_133);
  @Deprecated
  public static final DVRCoordinate VID_CII_134 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_134);
  @Deprecated
  public static final DVRCoordinate VID_CII_135 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_135);
  @Deprecated
  public static final DVRCoordinate VID_CII_136 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_136);
  @Deprecated
  public static final DVRCoordinate VID_CII_136A = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_136A);
  @Deprecated
  public static final DVRCoordinate VID_CII_137 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_137);
  @Deprecated
  public static final DVRCoordinate VID_CII_138 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_138);
  @Deprecated
  public static final DVRCoordinate VID_CII_139 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_139);
  @Deprecated
  public static final DVRCoordinate VID_CII_1310 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1310);
  @Deprecated
  public static final DVRCoordinate VID_CII_1311 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1311);
  @Deprecated
  public static final DVRCoordinate VID_CII_1312 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1312);
  @Deprecated
  public static final DVRCoordinate VID_CII_1313 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1313);
  @Deprecated
  public static final DVRCoordinate VID_CII_1314_1 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1314_1);
  @Deprecated
  public static final DVRCoordinate VID_CII_1314_2 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1314_2);
  @Deprecated
  public static final DVRCoordinate VID_CII_1315 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1315);
  @Deprecated
  public static final DVRCoordinate VID_CII_1316 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1316);
  @Deprecated
  public static final DVRCoordinate VID_CII_1317 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1317);
  public static final DVRCoordinate VID_CII_1317_1 = DVRHelper.createCoordinate (GROUP_ID, "cii", VERSION_1317_1);

  // UBL
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_100 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_100);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_110 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_110);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_120 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_120);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_121 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_121);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_123 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_123);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_130 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_130);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_131 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_131);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_132 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_132);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_133 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_133);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_134 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_134);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_135 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_135);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_136 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_136);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_136A = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_136A);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_137 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_137);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_138 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_138);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_139 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_139);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1310 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_1310);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1311 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_1311);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1312 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_1312);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1313 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_1313);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1314_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                         "ubl",
                                                                                         VERSION_1314_1);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1314_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                         "ubl",
                                                                                         VERSION_1314_2);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1315 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_1315);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1316 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_1316);
  @Deprecated
  public static final DVRCoordinate VID_UBL_INVOICE_1317 = DVRHelper.createCoordinate (GROUP_ID, "ubl", VERSION_1317);
  public static final DVRCoordinate VID_UBL_INVOICE_1317_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                         "ubl",
                                                                                         VERSION_1317_1);

  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_100 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_100);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_110 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_110);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_120 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_120);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_121 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_121);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_123 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_123);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_130 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_130);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_131 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_131);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_132 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_132);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_133 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_133);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_134 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_134);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_135 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_135);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_136 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_136);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_136A = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_136A);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_137 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_137);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_138 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_138);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_139 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                          "ubl-creditnote",
                                                                                          VERSION_139);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1310 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_1310);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1311 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_1311);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1312 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_1312);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1313 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_1313);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1314_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "ubl-creditnote",
                                                                                             VERSION_1314_1);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1314_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "ubl-creditnote",
                                                                                             VERSION_1314_2);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1315 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_1315);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1316 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_1316);
  @Deprecated
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1317 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                           "ubl-creditnote",
                                                                                           VERSION_1317);
  public static final DVRCoordinate VID_UBL_CREDIT_NOTE_1317_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "ubl-creditnote",
                                                                                             VERSION_1317_1);

  @NonNull
  private static ClassLoader _getCL ()
  {
    return EN16931Validation.class.getClassLoader ();
  }

  private EN16931Validation ()
  {}

  /**
   * Register all standard EN 16931 validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initEN16931 (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final String sPrefix = "/external/schematron/";

    // CII
    {
      final IReadableResource aInvoiceCII100Xslt = new ClassPathResource (sPrefix +
                                                                          "1.0.0/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_100)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII100Xslt,
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII110Xslt = new ClassPathResource (sPrefix +
                                                                          "1.1.0/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_110)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII110Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII120Xslt = new ClassPathResource (sPrefix +
                                                                          "1.2.0/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_120)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII120Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII121Xslt = new ClassPathResource (sPrefix +
                                                                          "1.2.1/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_121)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII121Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII123Xslt = new ClassPathResource (sPrefix +
                                                                          "1.2.3/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_123)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII123Xslt,
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII130Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.0/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_130)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII130Xslt,
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII131Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.1/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_131)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII131Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII132Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.2/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_132)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII132Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII133Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.3/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_133)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII133Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII134Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.4/cii/xslt/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_134)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII134Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII135Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.5/cii/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_135)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII135Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII136Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.6/cii/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_136)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII136Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      // Specific bugfix version for XRechnung 2.1.1 only
      final IReadableResource INVOICE_CII_136A_XSLT = new ClassPathResource (sPrefix +
                                                                             "1.3.6a/cii/EN16931-CII-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_136A)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (INVOICE_CII_136A_XSLT,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII137Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.7/cii/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_137)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII137Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII138Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.8/cii/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_138)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII138Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII139Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.9/cii/EN16931-CII-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_139)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII139Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1310Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.10/cii/EN16931-CII-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1310)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1310Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1311Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.11/cii/EN16931-CII-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1311)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1311Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1312Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.12/cii/EN16931-CII-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1312)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1312Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1313Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.13/cii/EN16931-CII-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1313)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1313Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1314_1Xslt = new ClassPathResource (sPrefix +
                                                                             "1.3.14.1/cii/EN16931-CII-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1314_1)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1314_1Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1314_2Xslt = new ClassPathResource (sPrefix +
                                                                             "1.3.14.2/cii/EN16931-CII-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1314_2)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1314_2Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1315Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.15/cii/EN16931-CII-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1315)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1315Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1316Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.16/cii/EN16931-CII-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1316)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1316Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1317Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.17/cii/EN16931-CII-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1317)
                   .displayNamePrefix ("EN 16931 CII ")
                   .deprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1317Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }
    {
      final IReadableResource aInvoiceCII1317_1Xslt = new ClassPathResource (sPrefix +
                                                                             "1.3.17.1/cii/EN16931-CII-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CII_1317_1)
                   .displayNamePrefix ("EN 16931 CII ")
                   .notDeprecated ()
                   .addXSD (CCIID16B.getXSDResource ())
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD16B (aInvoiceCII1317_1Xslt,
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .registerInto (aRegistry);
    }

    // UBL
    {
      // 1.0.0
      final IReadableResource aInvoiceUBL100Xslt = new ClassPathResource (sPrefix +
                                                                          "1.0.0/ubl/xslt/EN16931-UBL-model.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_100)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL100Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_100)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL100Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.1.0
      final IReadableResource aInvoiceUBL110Xslt = new ClassPathResource (sPrefix +
                                                                          "1.1.0/ubl/xslt/EN16931-UBL-model.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_110)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL110Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_110)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL110Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.2.0
      final IReadableResource aInvoiceUBL120Xslt = new ClassPathResource (sPrefix +
                                                                          "1.2.0/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_120)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL120Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_120)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL120Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.2.1
      final IReadableResource aInvoiceUBL121Xslt = new ClassPathResource (sPrefix +
                                                                          "1.2.1/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_121)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL121Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_121)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL121Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.2.3
      final IReadableResource aInvoiceUBL123Xslt = new ClassPathResource (sPrefix +
                                                                          "1.2.3/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_123)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL123Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_123)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL123Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.0
      final IReadableResource aInvoiceUBL130Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.0/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_130)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL130Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_130)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL130Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.1
      final IReadableResource aInvoiceUBL131Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.1/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_131)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL131Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_131)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL131Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.2
      final IReadableResource aInvoiceUBL132Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.2/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_132)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL132Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_132)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL132Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.3
      final IReadableResource aInvoiceUBL133Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.3/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_133)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL133Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_133)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL133Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.4
      final IReadableResource aInvoiceUBL134Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.4/ubl/xslt/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_134)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL134Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_134)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL134Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.5
      final IReadableResource aInvoiceUBL135Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.5/ubl/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_135)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL135Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_135)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL135Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.6
      final IReadableResource aInvoiceUBL136Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.6/ubl/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_136)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL136Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_136)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL136Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.6a
      // Specific bugfix version for XRechnung 2.1.1 only
      final IReadableResource INVOICE_UBL_136A_XSLT = new ClassPathResource (sPrefix +
                                                                             "1.3.6a/ubl/EN16931-UBL-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_136A)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_136A_XSLT,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_136A)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (INVOICE_UBL_136A_XSLT,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.7
      final IReadableResource aInvoiceUBL137Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.7/ubl/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_137)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL137Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_137)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL137Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.8
      final IReadableResource aInvoiceUBL138Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.8/ubl/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_138)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL138Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_138)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL138Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.9
      final IReadableResource aInvoiceUBL139Xslt = new ClassPathResource (sPrefix +
                                                                          "1.3.9/ubl/EN16931-UBL-validation.xslt",
                                                                          _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_139)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL139Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_139)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL139Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.10
      final IReadableResource aInvoiceUBL1310Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.10/ubl/EN16931-UBL-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1310)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1310Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1310)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1310Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.11
      final IReadableResource aInvoiceUBL1311Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.11/ubl/EN16931-UBL-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1311)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1311Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1311)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1311Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.12
      final IReadableResource aInvoiceUBL1312Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.12/ubl/EN16931-UBL-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1312)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1312Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1312)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1312Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.13
      final IReadableResource aInvoiceUBL1313Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.13/ubl/EN16931-UBL-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1313)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1313Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1313)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1313Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.14.1
      final IReadableResource aInvoiceUBL1314_1Xslt = new ClassPathResource (sPrefix +
                                                                             "1.3.14.1/ubl/EN16931-UBL-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1314_1)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1314_1Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1314_1)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1314_1Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.14.2
      final IReadableResource aInvoiceUBL1314_2Xslt = new ClassPathResource (sPrefix +
                                                                             "1.3.14.2/ubl/EN16931-UBL-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1314_2)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1314_2Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1314_2)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1314_2Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.15
      final IReadableResource aInvoiceUBL1315Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.15/ubl/EN16931-UBL-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1315)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1315Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1315)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1315Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.16
      final IReadableResource aInvoiceUBL1316Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.16/ubl/EN16931-UBL-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1316)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1316Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1316)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1316Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.17
      final IReadableResource aInvoiceUBL1317Xslt = new ClassPathResource (sPrefix +
                                                                           "1.3.17/ubl/EN16931-UBL-validation.xslt",
                                                                           _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1317)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1317Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1317)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1317Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
    {
      // 1.3.17.1
      final IReadableResource aInvoiceUBL1317_1Xslt = new ClassPathResource (sPrefix +
                                                                             "1.3.17.1/ubl/EN16931-UBL-validation.xslt",
                                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_INVOICE_1317_1)
                   .displayNamePrefix ("EN 16931 UBL Invoice ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1317_1Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_UBL_CREDIT_NOTE_1317_1)
                   .displayNamePrefix ("EN 16931 UBL Credit Note ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aInvoiceUBL1317_1Xslt,
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
  }
}
