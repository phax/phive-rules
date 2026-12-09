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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.time.Month;
import java.time.OffsetDateTime;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.junit.Test;

import com.helger.base.string.StringImplode;
import com.helger.collection.commons.ICommonsList;
import com.helger.datetime.helper.PDTFactory;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.diver.api.version.DVRVersionException;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.executorset.IValidationExecutorSetAlias;
import com.helger.phive.rules.shared.PhiveRulesTestHelper;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.phive.zugferd.mock.CTestFiles;

/**
 * Test class for class {@link ZugferdValidation}.
 *
 * @author Philip Helger
 */
public final class ZugferdValidationTest
{
  private static final OffsetDateTime DT_BEFORE_2_5_2 = PDTFactory.createOffsetDateTimeUTC (2026, Month.AUGUST, 31);
  private static final OffsetDateTime DT_AFTER_2_5_2 = PDTFactory.createOffsetDateTimeUTC (2026, Month.SEPTEMBER, 2);
  private static final OffsetDateTime DT_AFTER_2_6 = PDTFactory.createOffsetDateTimeUTC (2027, Month.JANUARY, 5);

  private static final String LATEST_ZUGFERD_VERSION = "2.6";
  private static final String LATEST_FACTURX_VERSION = "1.10";

  @Test
  public void testFilesExist ()
  {
    final ICommonsList <String> aFailures = PhiveRulesTestHelper.getAllMissingRuleResources (CTestFiles.VES_REGISTRY);
    assertTrue (StringImplode.getImploded ('\n', aFailures), aFailures.isEmpty ());
  }

  @Test
  public void testSchematronsValid ()
  {
    final ICommonsList <String> aFailures = PhiveRulesTestHelper.getAllIncorrectRuleResources (CTestFiles.VES_REGISTRY);
    assertTrue (StringImplode.getImploded ('\n', aFailures), aFailures.isEmpty ());
  }

  @NonNull
  private static IValidationExecutorSet <IValidationSourceXML> _resolve (@NonNull final String sGroupID,
                                                                         @NonNull final EZugferdProfile eProfile,
                                                                         @NonNull final String sVersion,
                                                                         @Nullable final OffsetDateTime aCheckDT) throws DVRVersionException
  {
    final DVRCoordinate aCoord = DVRCoordinate.create (sGroupID, eProfile.getArtifactID (), sVersion);
    final IValidationExecutorSet <IValidationSourceXML> ret = CTestFiles.VES_REGISTRY.getOfID (aCoord, aCheckDT);
    assertNotNull ("Failed to resolve '" + aCoord.getAsSingleID () + "'", ret);
    return ret;
  }

  /**
   * Resolve a Factur-X VES ID - all Factur-X VES are registered as aliases only.
   *
   * @param eProfile
   *        Profile to use
   * @param sVersion
   *        Version or pseudo version to resolve
   * @param aCheckDT
   *        Check date time for the "active" pseudo versions. May be <code>null</code>.
   * @return The resolved alias. Never <code>null</code>.
   * @throws DVRVersionException
   *         on error
   */
  @NonNull
  private static IValidationExecutorSetAlias <IValidationSourceXML> _resolveFacturX (@NonNull final EZugferdProfile eProfile,
                                                                                     @NonNull final String sVersion,
                                                                                     @Nullable final OffsetDateTime aCheckDT) throws DVRVersionException
  {
    final IValidationExecutorSet <IValidationSourceXML> aVES = _resolve (ZugferdValidation.GROUP_ID_FACTUR_X,
                                                                         eProfile,
                                                                         sVersion,
                                                                         aCheckDT);
    assertTrue (aVES instanceof IValidationExecutorSetAlias);
    return (IValidationExecutorSetAlias <IValidationSourceXML>) aVES;
  }

  @NonNull
  private static String _getLatestZugferdVersion252 (@NonNull final EZugferdProfile eProfile)
  {
    // Only Extended has a "-ph1" version, which sorts after the plain version
    return eProfile == EZugferdProfile.EXTENDED ? "2.5.2-ph1" : "2.5.2";
  }

  @NonNull
  private static String _getLatestFacturXVersion252 (@NonNull final EZugferdProfile eProfile)
  {
    return eProfile == EZugferdProfile.EXTENDED ? "1.0.9-2-ph1" : "1.0.9-2";
  }

  @Test
  public void testFacturXAliasesArePresent ()
  {
    for (final IValidationExecutorSet <IValidationSourceXML> aVES : CTestFiles.VES_REGISTRY.getAll ())
    {
      final DVRCoordinate aZugferdVESID = aVES.getID ();
      if (!ZugferdValidation.GROUP_ID_ZUGFERD.equals (aZugferdVESID.getGroupID ()))
        continue;

      // Every ZUGFeRD VES must have a Factur-X alias pointing to it
      final DVRCoordinate aFacturXVESID = ZugferdValidation.getMappedFacturXVESID (aZugferdVESID);
      assertNotNull (aFacturXVESID);

      final IValidationExecutorSet <IValidationSourceXML> aAlias = CTestFiles.VES_REGISTRY.getOfID (aFacturXVESID);
      assertNotNull (aFacturXVESID.getAsSingleID (), aAlias);
      assertTrue (aAlias instanceof IValidationExecutorSetAlias);
      assertEquals (aZugferdVESID,
                    ((IValidationExecutorSetAlias <IValidationSourceXML>) aAlias).getSourceVES ().getID ());
    }
  }

  @Test
  public void testFacturXAliasPseudoVersionOldest () throws Exception
  {
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final IValidationExecutorSetAlias <IValidationSourceXML> aAlias = _resolveFacturX (eProfile, "oldest", null);
      assertEquals ("1.0.3", aAlias.getID ().getVersionString ());
      assertEquals ("2.0.1", aAlias.getSourceVES ().getID ().getVersionString ());
    }
  }

  @Test
  public void testFacturXAliasPseudoVersionLatest () throws Exception
  {
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final IValidationExecutorSetAlias <IValidationSourceXML> aAlias = _resolveFacturX (eProfile, "latest", null);
      assertEquals (LATEST_FACTURX_VERSION, aAlias.getID ().getVersionString ());
      assertEquals (LATEST_ZUGFERD_VERSION, aAlias.getSourceVES ().getID ().getVersionString ());

      // Must be the same as resolving the ZUGFeRD side
      final IValidationExecutorSet <IValidationSourceXML> aZugferd = _resolve (ZugferdValidation.GROUP_ID_ZUGFERD,
                                                                               eProfile,
                                                                               "latest",
                                                                               null);
      assertEquals (LATEST_ZUGFERD_VERSION, aZugferd.getID ().getVersionString ());
      assertEquals (aZugferd, aAlias.getSourceVES ());
    }
  }

  @Test
  public void testFacturXAliasPseudoVersionLatestRelease () throws Exception
  {
    // No Snapshot versions are registered, so this is the same as "latest"
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
      assertEquals (LATEST_FACTURX_VERSION, _resolveFacturX (eProfile, "latest-release", null).getID ().getVersionString ());
  }

  @Test
  public void testFacturXAliasPseudoVersionLatestActive () throws Exception
  {
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      // Factur-X 1.0.9-2 (ZUGFeRD 2.5.2) is valid from 2026-09-01 onwards only
      // Factur-X 1.10.0 (ZUGFeRD 2.6) is valid from 2027-01-04 onwards only
      assertEquals ("1.0.9", _resolveFacturX (eProfile, "latest-active", DT_BEFORE_2_5_2).getID ().getVersionString ());
      assertEquals (_getLatestFacturXVersion252 (eProfile),
                    _resolveFacturX (eProfile, "latest-active", DT_AFTER_2_5_2).getID ().getVersionString ());
      assertEquals (LATEST_FACTURX_VERSION,
                    _resolveFacturX (eProfile, "latest-active", DT_AFTER_2_6).getID ().getVersionString ());

      // Same behaviour on the ZUGFeRD side
      assertEquals ("2.5",
                    _resolve (ZugferdValidation.GROUP_ID_ZUGFERD, eProfile, "latest-active", DT_BEFORE_2_5_2).getID ()
                                                                                                             .getVersionString ());
      assertEquals (_getLatestZugferdVersion252 (eProfile),
                    _resolve (ZugferdValidation.GROUP_ID_ZUGFERD, eProfile, "latest-active", DT_AFTER_2_5_2).getID ()
                                                                                                            .getVersionString ());
      assertEquals (LATEST_ZUGFERD_VERSION,
                    _resolve (ZugferdValidation.GROUP_ID_ZUGFERD, eProfile, "latest-active", DT_AFTER_2_6).getID ()
                                                                                                          .getVersionString ());
    }
  }

  @Test
  public void testFacturXAliasPseudoVersionLatestReleaseActive () throws Exception
  {
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      assertEquals ("1.0.9",
                    _resolveFacturX (eProfile, "latest-release-active", DT_BEFORE_2_5_2).getID ().getVersionString ());
      assertEquals (_getLatestFacturXVersion252 (eProfile),
                    _resolveFacturX (eProfile, "latest-release-active", DT_AFTER_2_5_2).getID ().getVersionString ());
      assertEquals (LATEST_FACTURX_VERSION,
                    _resolveFacturX (eProfile, "latest-release-active", DT_AFTER_2_6).getID ().getVersionString ());
    }
  }

  @Test
  public void testFacturXAliasPseudoVersionUsesSourceExecutors () throws Exception
  {
    for (final EZugferdProfile eProfile : EZugferdProfile.values ())
    {
      final IValidationExecutorSetAlias <IValidationSourceXML> aAlias = _resolveFacturX (eProfile, "latest", null);
      final IValidationExecutorSet <IValidationSourceXML> aZugferd = _resolve (ZugferdValidation.GROUP_ID_ZUGFERD,
                                                                               eProfile,
                                                                               "latest",
                                                                               null);
      assertEquals (aZugferd.getAllExecutors (), aAlias.getAllExecutors ());
      assertEquals (aZugferd.getStatus (), aAlias.getStatus ());
    }
  }
}
