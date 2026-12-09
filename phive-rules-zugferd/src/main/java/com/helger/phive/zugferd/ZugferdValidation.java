/*
 * Copyright (C) 2024-2026 Philip Helger (www.helger.com)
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
package com.helger.phive.zugferd;

import java.time.LocalDate;
import java.time.Month;
import java.time.OffsetDateTime;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.Nonempty;
import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.CommonsHashMap;
import com.helger.collection.commons.ICommonsList;
import com.helger.collection.commons.ICommonsMap;
import com.helger.datetime.helper.PDTFactory;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.diver.api.version.DVRVersion;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.en16931.EN16931Validation;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesCIIHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;

/**
 * Generic Facturae validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class ZugferdValidation
{
  public static final String GROUP_ID_ZUGFERD = "de.zugferd";
  public static final String GROUP_ID_FACTUR_X = "fr.factur-x";

  // v2.0.1
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_0_1_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                            "2.0.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_0_1_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                             "2.0.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_0_1_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.BASIC.getArtifactID (),
                                                                                          "2.0.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_0_1_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.EN16931.getArtifactID (),
                                                                                            "2.0.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_0_1_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                             "2.0.1");

  // v2.1
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_1_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                          "2.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_1_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                           "2.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_1_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                        EZugferdProfile.BASIC.getArtifactID (),
                                                                                        "2.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_1_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.EN16931.getArtifactID (),
                                                                                          "2.1");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_1_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                           "2.1");

  // v2.2
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_2_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                          "2.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_2_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                           "2.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_2_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                        EZugferdProfile.BASIC.getArtifactID (),
                                                                                        "2.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_2_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.EN16931.getArtifactID (),
                                                                                          "2.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_2_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                           "2.2");

  // v2.3.2
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_2_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                            "2.3.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_2_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                             "2.3.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_2_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.BASIC.getArtifactID (),
                                                                                          "2.3.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_2_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.EN16931.getArtifactID (),
                                                                                            "2.3.2");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_2_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                             "2.3.2");

  // v2.3.3
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_3_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                            "2.3.3");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_3_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                             "2.3.3");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_3_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.BASIC.getArtifactID (),
                                                                                          "2.3.3");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_3_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.EN16931.getArtifactID (),
                                                                                            "2.3.3");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_3_3_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                             "2.3.3");

  // v2.4
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_4_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                          "2.4");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_4_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                           "2.4");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_4_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                        EZugferdProfile.BASIC.getArtifactID (),
                                                                                        "2.4");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_4_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.EN16931.getArtifactID (),
                                                                                          "2.4");
  @Deprecated
  public static final DVRCoordinate VID_ZUGFERD_2_4_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                           "2.4");

  // v2.5
  public static final DVRCoordinate VID_ZUGFERD_2_5_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                          "2.5");
  public static final DVRCoordinate VID_ZUGFERD_2_5_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                           "2.5");
  public static final DVRCoordinate VID_ZUGFERD_2_5_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                        EZugferdProfile.BASIC.getArtifactID (),
                                                                                        "2.5");
  public static final DVRCoordinate VID_ZUGFERD_2_5_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.EN16931.getArtifactID (),
                                                                                          "2.5");
  public static final DVRCoordinate VID_ZUGFERD_2_5_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                           "2.5");

  // v2.5.2 - effective date according to the Factur-X 1.09.2 release metadata
  public static final LocalDate VALID_FROM_2_5_2 = PDTFactory.createLocalDate (2026, Month.SEPTEMBER, 1);
  public static final OffsetDateTime VALID_FROM_2_5_2_UTC = PDTFactory.createOffsetDateTimeUTC (VALID_FROM_2_5_2);

  public static final DVRCoordinate VID_ZUGFERD_2_5_2_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                            "2.5.2");
  public static final DVRCoordinate VID_ZUGFERD_2_5_2_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                             "2.5.2");
  public static final DVRCoordinate VID_ZUGFERD_2_5_2_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.BASIC.getArtifactID (),
                                                                                          "2.5.2");
  public static final DVRCoordinate VID_ZUGFERD_2_5_2_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                            EZugferdProfile.EN16931.getArtifactID (),
                                                                                            "2.5.2");
  public static final DVRCoordinate VID_ZUGFERD_2_5_2_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                             EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                             "2.5.2");

  // v2.5.2-ph1 - Extended only, with a faster BR-FXEXT-08
  public static final DVRCoordinate VID_ZUGFERD_2_5_2_PH1_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                                 EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                                 "2.5.2-ph1");

  // v2.6 - effective date according to the Factur-X 1.10.0 release metadata
  public static final LocalDate VALID_FROM_2_6 = PDTFactory.createLocalDate (2027, Month.JANUARY, 4);
  public static final OffsetDateTime VALID_FROM_2_6_UTC = PDTFactory.createOffsetDateTimeUTC (VALID_FROM_2_6);

  public static final DVRCoordinate VID_ZUGFERD_2_6_MINIMUM = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.MINIMUM.getArtifactID (),
                                                                                          "2.6");
  public static final DVRCoordinate VID_ZUGFERD_2_6_BASIC_WL = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.BASIC_WL.getArtifactID (),
                                                                                           "2.6");
  public static final DVRCoordinate VID_ZUGFERD_2_6_BASIC = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                        EZugferdProfile.BASIC.getArtifactID (),
                                                                                        "2.6");
  public static final DVRCoordinate VID_ZUGFERD_2_6_EN16931 = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                          EZugferdProfile.EN16931.getArtifactID (),
                                                                                          "2.6");
  public static final DVRCoordinate VID_ZUGFERD_2_6_EXTENDED = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                                                           EZugferdProfile.EXTENDED.getArtifactID (),
                                                                                           "2.6");

  // Global version map
  private static final ICommonsMap <DVRVersion, DVRVersion> ZUGFERD_TO_FACTURX_MAP = new CommonsHashMap <> ();
  static
  {
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.0.1"), DVRVersion.parseOrNull ("1.0.3"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.1"), DVRVersion.parseOrNull ("1.0.5"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.2"), DVRVersion.parseOrNull ("1.0.6"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.3.2"), DVRVersion.parseOrNull ("1.0.7-2"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.3.3"), DVRVersion.parseOrNull ("1.0.7-3"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.4"), DVRVersion.parseOrNull ("1.0.8"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.5"), DVRVersion.parseOrNull ("1.0.9"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.5.2"), DVRVersion.parseOrNull ("1.0.9-2"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.5.2-ph1"), DVRVersion.parseOrNull ("1.0.9-2-ph1"));
    ZUGFERD_TO_FACTURX_MAP.put (DVRVersion.parseOrNull ("2.6"), DVRVersion.parseOrNull ("1.10.0"));
  }

  private ZugferdValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return ZugferdValidation.class.getClassLoader ();
  }

  @Nullable
  public static DVRCoordinate getMappedFacturXVESID (@NonNull final DVRCoordinate aZugferdVESID)
  {
    ValueEnforcer.notNull (aZugferdVESID, "ZugferdVESID");
    final DVRVersion aFacturXVersion = ZUGFERD_TO_FACTURX_MAP.get (aZugferdVESID.getVersionObj ());
    if (aFacturXVersion == null)
      return null;

    return new DVRCoordinate (GROUP_ID_FACTUR_X, aZugferdVESID.getArtifactID (), aFacturXVersion);
  }

  /**
   * Get the XML Schema resource of a specific ZUGFeRD profile. This method is only applicable for
   * ZUGFeRD 2.4 and later, because the previous versions use a different file naming scheme.
   *
   * @param sZugferdVersion
   *        The ZUGFeRD version to use. May neither be <code>null</code> nor empty.
   * @param eProfile
   *        The ZUGFeRD profile to use. May not be <code>null</code>.
   * @return The XML Schema resource of that profile. Never <code>null</code>.
   * @since 4.5.3
   */
  @NonNull
  public static ClassPathResource getXSDResource24onwards (@NonNull @Nonempty final String sZugferdVersion,
                                                           @NonNull final EZugferdProfile eProfile)
  {
    ValueEnforcer.notEmpty (sZugferdVersion, "ZugferdVersion");
    ValueEnforcer.notNull (eProfile, "Profile");

    return new ClassPathResource ("/external/schemas/" +
                                  sZugferdVersion +
                                  "/" +
                                  eProfile.getFolderName () +
                                  "/FACTUR-X_" +
                                  eProfile.getFilenameSuffix24onwards () +
                                  ".xsd",
                                  _getCL ());
  }

  private static VesXmlBuilder.@NonNull Alias _createFacturXAlias (@NonNull final DVRCoordinate aVESID,
                                                                   @NonNull final EZugferdProfile eProfile)
  {
    final DVRCoordinate aFacturXVESID = getMappedFacturXVESID (aVESID);
    return new VesXmlBuilder.Alias (aFacturXVESID,
                                    "Factur-X " +
                                                   aFacturXVESID.getVersionString () +
                                                   " (" +
                                                   eProfile.getDisplayName () +
                                                   ")");
  }

  /**
   * @return A list of all prerequisite validation execution set coordinates that must already be
   *         registered before {@link #initZugferd(IValidationExecutorSetRegistry)} is called.
   *         Shares the same data basis as the initialization method. Never <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <DVRCoordinate> getAllPrerequisites ()
  {
    return new CommonsArrayList <> (EN16931Validation.VID_CII_131, EN16931Validation.VID_CII_137);
  }

  /**
   * Register all standard Zugferd validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  public static void initZugferd (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_1 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_131);
    final IValidationExecutorSet <IValidationSourceXML> aVESCII_1_3_7 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                       EN16931Validation.VID_CII_137);

    // Zugferd 2.0.1 / Factur-X 1.0.3
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.0.1";
      final String sProfileNamePart = switch (eProfile)
      {
        case MINIMUM, BASIC_WL -> "basicwl_minimum";
        case BASIC, EN16931 -> "en16931";
        case EXTENDED -> "extended";
        default -> throw new IllegalStateException ();
      };
      final var aVESchematron = PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource ("/external/schematron/" +
                                                                                               sZugferdVersion +
                                                                                               "/zugferd2p0_" +
                                                                                               sProfileNamePart +
                                                                                               ".xslt",
                                                                                               _getCL ()),
                                                                        PhiveRulesXsltProcessor.PHOXTROT,
                                                                        null);

      // Register as Zugferd
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);
      final String sDisplayName = "ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")";
      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName (sDisplayName)
                   .deprecated ()
                   .addXSD (new ClassPathResource ("/external/schemas/" +
                                                   sZugferdVersion +
                                                   "/" +
                                                   sProfileNamePart +
                                                   "/zugferd2p0_" +
                                                   sProfileNamePart +
                                                   ".xsd",
                                                   _getCL ()))
                   .addSchematron (aVESchematron)
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }

    // Zugferd 2.1 / Factur-X 1.0.5
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.1";
      final String sFilenameSuffix = eProfile == EZugferdProfile.BASIC_WL ? "BASIC-WL" : eProfile.getFilenameSuffix ();

      final var aVESchematron = PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource ("/external/schematron/" +
                                                                                               sZugferdVersion +
                                                                                               "/FACTUR-X_" +
                                                                                               sFilenameSuffix +
                                                                                               ".xslt",
                                                                                               _getCL ()),
                                                                        PhiveRulesXsltProcessor.PHOXTROT,
                                                                        null);

      // Register as Zugferd
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);
      final String sDisplayName = "ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")";
      if (eProfile == EZugferdProfile.EN16931)
      {
        // Based on 1.3.1
        VesXmlBuilder.builder ()
                     .vesID (aVESID)
                     .displayName (sDisplayName)
                     .deprecated ()
                     .basedOn (aVESCII_1_3_1)
                     .addSchematron (aVESchematron)
                     .addAlias (_createFacturXAlias (aVESID, eProfile))
                     .registerInto (aRegistry);
      }
      else
      {
        VesXmlBuilder.builder ()
                     .vesID (aVESID)
                     .displayName (sDisplayName)
                     .deprecated ()
                     .addXSD (new ClassPathResource ("/external/schemas/" +
                                                     sZugferdVersion +
                                                     "/" +
                                                     eProfile.getFolderName () +
                                                     "/FACTUR-X_" +
                                                     sFilenameSuffix +
                                                     ".xsd",
                                                     _getCL ()))
                     .addSchematron (aVESchematron)
                     .addAlias (_createFacturXAlias (aVESID, eProfile))
                     .registerInto (aRegistry);
      }
    }

    // Zugferd 2.2 / Factur-X 1.0.6
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.2";
      final String sFilenameSuffix = eProfile == EZugferdProfile.BASIC_WL ? "BASIC-WL" : eProfile.getFilenameSuffix ();

      final var aVESchematron = PhiveRulesCIIHelper.createXslt2CiiD16B (new ClassPathResource ("/external/schematron/" +
                                                                                               sZugferdVersion +
                                                                                               "/FACTUR-X_" +
                                                                                               sFilenameSuffix +
                                                                                               ".xslt",
                                                                                               _getCL ()),
                                                                        PhiveRulesXsltProcessor.PHOXTROT,
                                                                        null);

      // Register as Zugferd
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);
      final String sDisplayName = "ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")";
      if (eProfile == EZugferdProfile.EN16931)
      {
        // Based on 1.3.7-SNAPSHOT
        VesXmlBuilder.builder ()
                     .vesID (aVESID)
                     .displayName (sDisplayName)
                     .deprecated ()
                     .basedOn (aVESCII_1_3_7)
                     .addSchematron (aVESchematron)
                     .addAlias (_createFacturXAlias (aVESID, eProfile))
                     .registerInto (aRegistry);
      }
      else
      {
        VesXmlBuilder.builder ()
                     .vesID (aVESID)
                     .displayName (sDisplayName)
                     .deprecated ()
                     .addXSD (new ClassPathResource ("/external/schemas/" +
                                                     sZugferdVersion +
                                                     "/" +
                                                     eProfile.getFolderName () +
                                                     "/FACTUR-X_" +
                                                     sFilenameSuffix +
                                                     ".xsd",
                                                     _getCL ()))
                     .addSchematron (aVESchematron)
                     .addAlias (_createFacturXAlias (aVESID, eProfile))
                     .registerInto (aRegistry);
      }
    }

    // Zugferd 2.3.2 / Factur-X 1.0.7-2
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.3.2";
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);

      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName ("ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")")
                   .deprecated ()
                   .addXSD (new ClassPathResource ("/external/schemas/" +
                                                   sZugferdVersion +
                                                   "/" +
                                                   eProfile.getFolderName () +
                                                   "/Factur-X_1.07.2_" +
                                                   eProfile.getFilenameSuffix () +
                                                   ".xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource ("/external/schematron/" +
                                                                                                  sZugferdVersion +
                                                                                                  "/Factur-X_1.07.2_" +
                                                                                                  eProfile.getFilenameSuffix () +
                                                                                                  ".xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }

    // Zugferd 2.3.3 / Factur-X 1.0.7-3
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.3.3";
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);

      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName ("ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")")
                   .deprecated ()
                   .addXSD (new ClassPathResource ("/external/schemas/" +
                                                   sZugferdVersion +
                                                   "/" +
                                                   eProfile.getFolderName () +
                                                   "/Factur-X_1.07.3_" +
                                                   eProfile.getFilenameSuffix () +
                                                   ".xsd",
                                                   _getCL ()))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource ("/external/schematron/" +
                                                                                                  sZugferdVersion +
                                                                                                  "/Factur-X_1.07.3_" +
                                                                                                  eProfile.getFilenameSuffix () +
                                                                                                  ".xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }

    // Zugferd 2.4 / Factur-X 1.0.8
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.4";
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);

      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName ("ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")")
                   .deprecated ()
                   .addXSD (getXSDResource24onwards (sZugferdVersion, eProfile))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource ("/external/schematron/" +
                                                                                                  sZugferdVersion +
                                                                                                  "/FACTUR-X_" +
                                                                                                  eProfile.getFilenameSuffix24onwards () +
                                                                                                  ".xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }

    // Zugferd 2.5 / Factur-X 1.0.9
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.5";
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);

      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName ("ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")")
                   .notDeprecated ()
                   .addXSD (getXSDResource24onwards (sZugferdVersion, eProfile))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource ("/external/schematron/" +
                                                                                                  sZugferdVersion +
                                                                                                  "/FACTUR-X_" +
                                                                                                  eProfile.getFilenameSuffix24onwards () +
                                                                                                  ".xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }

    // Zugferd 2.5.2 / Factur-X 1.0.9-2
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.5.2";
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);

      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName ("ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")")
                   .notDeprecated ()
                   .validFrom (VALID_FROM_2_5_2_UTC)
                   .addXSD (getXSDResource24onwards (sZugferdVersion, eProfile))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource ("/external/schematron/" +
                                                                                                  sZugferdVersion +
                                                                                                  "/FACTUR-X_" +
                                                                                                  eProfile.getFilenameSuffix24onwards () +
                                                                                                  ".xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }

    // Zugferd 2.5.2-ph1 / Factur-X 1.0.9-2-ph1 - Extended only, with a faster BR-FXEXT-08
    {
      final String sZugferdVersion = "2.5.2-ph1";
      final EZugferdProfile eProfile = EZugferdProfile.EXTENDED;
      final DVRCoordinate aVESID = VID_ZUGFERD_2_5_2_PH1_EXTENDED;

      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName ("ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")")
                   .notDeprecated ()
                   .validFrom (VALID_FROM_2_5_2_UTC)
                   .addXSD (getXSDResource24onwards ("2.5.2", eProfile))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource ("/external/schematron/" +
                                                                                                  sZugferdVersion +
                                                                                                  "/FACTUR-X_" +
                                                                                                  eProfile.getFilenameSuffix24onwards () +
                                                                                                  ".xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }

    // Zugferd 2.6 / Factur-X 1.10.0 - contains the faster BR-FXEXT-08 of 2.5.2-ph1 upstream
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final String sZugferdVersion = "2.6";
      final DVRCoordinate aVESID = DVRHelper.createCoordinate (GROUP_ID_ZUGFERD,
                                                               eProfile.getArtifactID (),
                                                               sZugferdVersion);

      VesXmlBuilder.builder ()
                   .vesID (aVESID)
                   .displayName ("ZUGFeRD " + sZugferdVersion + " (" + eProfile.getDisplayName () + ")")
                   .notDeprecated ()
                   .validFrom (VALID_FROM_2_6_UTC)
                   .addXSD (getXSDResource24onwards (sZugferdVersion, eProfile))
                   .addSchematron (PhiveRulesCIIHelper.createXslt2CiiD22B (new ClassPathResource ("/external/schematron/" +
                                                                                                  sZugferdVersion +
                                                                                                  "/FACTUR-X_" +
                                                                                                  eProfile.getFilenameSuffix24onwards () +
                                                                                                  ".xslt",
                                                                                                  _getCL ()),
                                                                           PhiveRulesXsltProcessor.PHOXTROT,
                                                                           null))
                   .addAlias (_createFacturXAlias (aVESID, eProfile))
                   .registerInto (aRegistry);
    }
  }
}
