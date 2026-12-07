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
package com.helger.phive.france;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesCIIHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;

/**
 * France PPF Flux 1 (e-invoicing &amp; e-reporting) validation configuration. Flux 1 is provided in
 * two trajectories: the base "Démarrage" profile and the full "Cible" profile, each available for
 * UBL and CII.
 *
 * @author Philip Helger
 * @since 4.5.0
 */
@Immutable
public final class FranceFlux1Validation
{
  public static final String GROUP_ID = "fr.ctc.flux1";

  // v0.2
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_INV_DEMARRAGE_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                     "ubl-invoice-demarrage",
                                                                                                     "0.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_INV_CIBLE_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "ubl-invoice-cible",
                                                                                                 "0.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_CN_DEMARRAGE_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "ubl-creditnote-demarrage",
                                                                                                    "0.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_CN_CIBLE_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-creditnote-cible",
                                                                                                "0.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_CII_DEMARRAGE_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "cii-demarrage",
                                                                                                 "0.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_CII_CIBLE_0_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "cii-cible",
                                                                                             "0.2");

  // v1.1
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_INV_DEMARRAGE_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                     "ubl-invoice-demarrage",
                                                                                                     "1.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_INV_CIBLE_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "ubl-invoice-cible",
                                                                                                 "1.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_CN_DEMARRAGE_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "ubl-creditnote-demarrage",
                                                                                                    "1.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_UBL_CN_CIBLE_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-creditnote-cible",
                                                                                                "1.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_CII_DEMARRAGE_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "cii-demarrage",
                                                                                                 "1.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_FR_FLUX1_CII_CIBLE_1_1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "cii-cible",
                                                                                             "1.1");

  // v1.2
  public static final DVRCoordinate VID_FR_FLUX1_UBL_INV_DEMARRAGE_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                     "ubl-invoice-demarrage",
                                                                                                     "1.2");
  public static final DVRCoordinate VID_FR_FLUX1_UBL_INV_CIBLE_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "ubl-invoice-cible",
                                                                                                 "1.2");
  public static final DVRCoordinate VID_FR_FLUX1_UBL_CN_DEMARRAGE_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                    "ubl-creditnote-demarrage",
                                                                                                    "1.2");
  public static final DVRCoordinate VID_FR_FLUX1_UBL_CN_CIBLE_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "ubl-creditnote-cible",
                                                                                                "1.2");
  public static final DVRCoordinate VID_FR_FLUX1_CII_DEMARRAGE_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "cii-demarrage",
                                                                                                 "1.2");
  public static final DVRCoordinate VID_FR_FLUX1_CII_CIBLE_1_2 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "cii-cible",
                                                                                             "1.2");

  private FranceFlux1Validation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return FranceFlux1Validation.class.getClassLoader ();
  }

  /**
   * Register all France PPF Flux 1 validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initFranceFlux1 (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final String sPrefix = "/external/schematron/flux1/";
    // The AIFE XSDs are versioned separately from the Schematron rules - they were published with
    // the Flux 1 v1.0 package and are unchanged since
    final String sXsdPrefix = "/external/schemas/flux1/1.0/";

    // v0.2
    {
      final String sPrefix0 = sPrefix + "0.2/xslt/";

      // Démarrage (base trajectory)
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_INV_DEMARRAGE_0_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Invoice Démarrage ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-demarrage/F1BASE_UBL-invoice-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_DEMARRAGE_v0_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_CN_DEMARRAGE_0_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Credit Note Démarrage ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-demarrage/F1BASE_UBL-CreditNote-2.1.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_DEMARRAGE_v0_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_CII_DEMARRAGE_0_2)
                   .displayNamePrefix ("France PPF Flux 1 CII Démarrage ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix +
                                                   "cii-demarrage/uncefact/data/standard/F1BASE_CrossIndustryInvoice_100pD22B.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource (sPrefix0 +
                                                                                                  "PPF_Flux1_CII_1_8_DEMARRAGE_v0_2.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);

      // Cible (full trajectory) - a strict superset of the Démarrage rules
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_INV_CIBLE_0_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Invoice Cible ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-cible/F1FULL_UBL_invoice-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_CIBLE_v0_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_CN_CIBLE_0_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Credit Note Cible ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-cible/F1FULL_UBL_CreditNote-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_CIBLE_v0_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_CII_CIBLE_0_2)
                   .displayNamePrefix ("France PPF Flux 1 CII Cible ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix +
                                                   "cii-cible/uncefact/data/standard/F1FULL_CrossIndustryInvoice_100pD22B.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource (sPrefix0 +
                                                                                                  "PPF_Flux1_CII_1_8_CIBLE_v0_2.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);
    }

    // v1.1
    {
      final String sPrefix0 = sPrefix + "1.1/xslt/";

      // Démarrage (base trajectory)
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_INV_DEMARRAGE_1_1)
                   .displayNamePrefix ("France PPF Flux 1 UBL Invoice Démarrage ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-demarrage/F1BASE_UBL-invoice-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_DEMARRAGE_v1_1.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_CN_DEMARRAGE_1_1)
                   .displayNamePrefix ("France PPF Flux 1 UBL Credit Note Démarrage ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-demarrage/F1BASE_UBL-CreditNote-2.1.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_DEMARRAGE_v1_1.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_CII_DEMARRAGE_1_1)
                   .displayNamePrefix ("France PPF Flux 1 CII Démarrage ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix +
                                                   "cii-demarrage/uncefact/data/standard/F1BASE_CrossIndustryInvoice_100pD22B.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource (sPrefix0 +
                                                                                                  "PPF_Flux1_CII_1_8_DEMARRAGE_v1_1.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);

      // Cible (full trajectory) - a strict superset of the Démarrage rules
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_INV_CIBLE_1_1)
                   .displayNamePrefix ("France PPF Flux 1 UBL Invoice Cible ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-cible/F1FULL_UBL_invoice-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_CIBLE_v1_1.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_CN_CIBLE_1_1)
                   .displayNamePrefix ("France PPF Flux 1 UBL Credit Note Cible ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-cible/F1FULL_UBL_CreditNote-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_8_CIBLE_v1_1.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_CII_CIBLE_1_1)
                   .displayNamePrefix ("France PPF Flux 1 CII Cible ")
                   .deprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix +
                                                   "cii-cible/uncefact/data/standard/F1FULL_CrossIndustryInvoice_100pD22B.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource (sPrefix0 +
                                                                                                  "PPF_Flux1_CII_1_8_CIBLE_v1_1.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);
    }

    // v1.2
    {
      final String sPrefix0 = sPrefix + "1.2/xslt/";

      // Démarrage (base trajectory)
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_INV_DEMARRAGE_1_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Invoice Démarrage ")
                   .notDeprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-demarrage/F1BASE_UBL-invoice-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_9_DEMARRAGE_v1_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_CN_DEMARRAGE_1_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Credit Note Démarrage ")
                   .notDeprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-demarrage/F1BASE_UBL-CreditNote-2.1.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_9_DEMARRAGE_v1_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_CII_DEMARRAGE_1_2)
                   .displayNamePrefix ("France PPF Flux 1 CII Démarrage ")
                   .notDeprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix +
                                                   "cii-demarrage/uncefact/data/standard/F1BASE_CrossIndustryInvoice_100pD22B.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource (sPrefix0 +
                                                                                                  "PPF_Flux1_CII_1_9_DEMARRAGE_v1_2.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);

      // Cible (full trajectory) - a strict superset of the Démarrage rules
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_INV_CIBLE_1_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Invoice Cible ")
                   .notDeprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-cible/F1FULL_UBL_invoice-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_9_CIBLE_v1_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_UBL_CN_CIBLE_1_2)
                   .displayNamePrefix ("France PPF Flux 1 UBL Credit Note Cible ")
                   .notDeprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix + "ubl-cible/F1FULL_UBL_CreditNote-2.1.xsd", _getCL ()))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPrefix0 +
                                                                                                "PPF_Flux1_UBL_1_9_CIBLE_v1_2.xslt",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_FR_FLUX1_CII_CIBLE_1_2)
                   .displayNamePrefix ("France PPF Flux 1 CII Cible ")
                   .notDeprecated ()
                   .addXSD (new ClassPathResource (sXsdPrefix +
                                                   "cii-cible/uncefact/data/standard/F1FULL_CrossIndustryInvoice_100pD22B.xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource (sPrefix0 +
                                                                                                  "PPF_Flux1_CII_1_9_CIBLE_v1_2.xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.SAXON,
                                                                           null))
                   .registerInto (aRegistry);
    }
  }
}
