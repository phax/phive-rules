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
package com.helger.phive.eracun.mock;

import static org.junit.Assert.assertTrue;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.CommonsHashSet;
import com.helger.collection.commons.ICommonsList;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.phive.api.executorset.ValidationExecutorSetRegistry;
import com.helger.phive.api.mock.PhiveTestFile;
import com.helger.phive.en16931.EN16931Validation;
import com.helger.phive.eracun.HReRacunValidation;
import com.helger.phive.xml.source.IValidationSourceXML;

@SuppressWarnings ("deprecation")
@Immutable
public final class CTestFiles
{
  public static final ValidationExecutorSetRegistry <IValidationSourceXML> VES_REGISTRY = new ValidationExecutorSetRegistry <> ();
  static
  {
    EN16931Validation.initEN16931 (VES_REGISTRY);
    HReRacunValidation.init (VES_REGISTRY);
  }

  private CTestFiles ()
  {}

  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <PhiveTestFile> getAllTestFiles ()
  {
    final ICommonsList <PhiveTestFile> ret = new CommonsArrayList <> ();
    for (final DVRCoordinate aESID : new DVRCoordinate [] { HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_100,
                                                            HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_100,

                                                            HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_101,
                                                            HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_101,

                                                            HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_102,
                                                            HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_102,

                                                            HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_103,
                                                            HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_103,

                                                            HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_104,
                                                            HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_104,

                                                            HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_105,
                                                            HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_105,

                                                            HReRacunValidation.VID_HR_ERACUN_EIZVJESTAVANJE_10 })
    {
      for (final IReadableResource aRes : getAllMatchingTestFiles (aESID))
      {
        assertTrue ("Not existing test file: " + aRes.getPath (), aRes.exists ());
        ret.add (PhiveTestFile.createGoodCase (aRes, aESID));
      }
      ret.addAll (getAllBadTestFiles (aESID));
    }
    return ret;
  }

  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <? extends IReadableResource> getAllMatchingTestFiles (@NonNull final DVRCoordinate aVESID)
  {
    ValueEnforcer.notNull (aVESID, "VESID");

    final String sPrefix = "/external/test-files/";

    // 1.0.0
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_100))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.0/" + x));
    }
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_100))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.0/" + x));
    }

    // 1.0.1
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_101))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.1/" + x));
    }
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_101))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.1/" + x));
    }

    // 1.0.2
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_102))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.2/" + x));
    }
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_102))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.2/" + x));
    }

    // 1.0.3
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_103))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.3/" + x));
    }
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_103))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.3/" + x));
    }

    // 1.0.4
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_104))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.4/" + x));
    }
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_104))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.4/" + x));
    }

    // 1.0.5
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_CREDITNOTE_105))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.5/" + x));
    }
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_UBL_INVOICE_105))
    {
      // No test files
      return new CommonsArrayList <> (new String [] {}, x -> new ClassPathResource (sPrefix + "1.0.5/" + x));
    }

    // eIzvjestavanje 1.0
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_EIZVJESTAVANJE_10))
    {
      return new CommonsArrayList <> (new String [] { "EvidentirajNaplatuZahtjev.xml",
                                                      "EvidentirajOdbijanjeZahtjev.xml",
                                                      "EvidentirajIsporukuZaKojuNijeIzdanERacunZahtjev.xml",
                                                      "OvlastenjaFiskalizacijeZahtjev.xml" },
                                      x -> new ClassPathResource (sPrefix + "1.0/good/" + x));
    }

    throw new IllegalArgumentException ("Invalid VESID: " + aVESID);
  }

  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <PhiveTestFile> getAllBadTestFiles (@NonNull final DVRCoordinate aVESID)
  {
    ValueEnforcer.notNull (aVESID, "VESID");

    final String sPrefix = "/external/test-files/";

    final ICommonsList <PhiveTestFile> ret = new CommonsArrayList <> ();
    if (aVESID.equals (HReRacunValidation.VID_HR_ERACUN_EIZVJESTAVANJE_10))
    {
      // Invalid "nacinPlacanja" code - see issue #89
      ret.add (new PhiveTestFile (new ClassPathResource (sPrefix + "1.0/bad/bad-nacinPlacanja.xml"),
                                  aVESID,
                                  new CommonsHashSet <> ("")));
    }
    return ret;
  }
}
