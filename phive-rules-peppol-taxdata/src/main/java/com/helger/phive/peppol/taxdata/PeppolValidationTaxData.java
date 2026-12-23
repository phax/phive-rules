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
package com.helger.phive.peppol.taxdata;

import java.time.LocalDate;
import java.time.Month;
import java.time.OffsetDateTime;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.ICommonsList;
import com.helger.datetime.helper.PDTFactory;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.peppol.om.tdd.jaxb.PeppolOMTDD10Marshaller;
import com.helger.peppol.sk.tdd.jaxb.PeppolSKTDD100Marshaller;
import com.helger.peppol.uae.tdd.jaxb.PeppolUAETDD10Marshaller;
import com.helger.peppol.vida.tdd.jaxb.PeppolViDATDD100Marshaller;
import com.helger.peppol.vida.tdd.jaxb.PeppolViDATDD110Marshaller;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Peppol Tax Data validation configuration
 *
 * @author Philip Helger
 * @since 4.1.2
 */
@Immutable
public final class PeppolValidationTaxData
{
  public static final String GROUP_ID = "org.peppol.taxdata";

  // AE
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_AE_1_0_0 = DVRHelper.createCoordinate (GROUP_ID, "ae", "1.0.0");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_AE_1_0_1 = DVRHelper.createCoordinate (GROUP_ID, "ae", "1.0.1");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_AE_1_0_2 = DVRHelper.createCoordinate (GROUP_ID, "ae", "1.0.2");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_AE_1_0_3 = DVRHelper.createCoordinate (GROUP_ID, "ae", "1.0.3");
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_AE_1_0_4 = DVRHelper.createCoordinate (GROUP_ID, "ae", "1.0.4");
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_AE_1_0_5 = DVRHelper.createCoordinate (GROUP_ID, "ae", "1.0.5");

  // OM
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_OM_1_0_0 = DVRHelper.createCoordinate (GROUP_ID, "om", "1.0.0");
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_OM_1_0_1 = DVRHelper.createCoordinate (GROUP_ID, "om", "1.0.1");
  // 1.0.2 from 2027-02-01 (released 2026-12-23, mandatory date decided by the Peppol Authority of Oman)
  public static final LocalDate TDD_OM_1_0_2_VALID_PER = PDTFactory.createLocalDate (2027, Month.FEBRUARY, 1);
  public static final OffsetDateTime TDD_OM_1_0_2_VALID_PER_UTC = PDTFactory.createOffsetDateTimeUTC (TDD_OM_1_0_2_VALID_PER);
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_OM_1_0_2 = DVRHelper.createCoordinate (GROUP_ID, "om", "1.0.2");

  // SK
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_SK_1_0_0 = DVRHelper.createCoordinate (GROUP_ID, "sk", "1.0.0");
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_SK_1_1_0 = DVRHelper.createCoordinate (GROUP_ID, "sk", "1.1.0");

  // ViDA Pilot
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_VIDA_1_0_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "vida",
                                                                                                "1.0.0");
  public static final DVRCoordinate VID_OPENPEPPOL_TDD_VIDA_1_1_0 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                "vida",
                                                                                                "1.1.0");

  private PeppolValidationTaxData ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return PeppolValidationTaxData.class.getClassLoader ();
  }

  @SuppressWarnings ("removal")
  public static void init (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final String BASE_PATH_SCH = "external/schematron/tdd/";

    // AE
    {
      final ICommonsList <ClassPathResource> aXsds100 = PeppolUAETDD10Marshaller.getAllXSDs ();
      final MapBasedNamespaceContext aNsCtx = PeppolUAETDD10Marshaller.createNamespaceContext ();

      // TDD AE 1.0.0
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_AE_1_0_0)
                   .displayName ("AE Tax Data Document 1.0.0")
                   .deprecated ()
                   .addXSD (aXsds100)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "ae/xslt/peppol-ae-tdd-1.0.0.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);

      // TDD AE 1.0.1
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_AE_1_0_1)
                   .displayName ("AE Tax Data Document 1.0.1")
                   .deprecated ()
                   .addXSD (aXsds100)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "ae/xslt/peppol-ae-tdd-1.0.1.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // TDD AE 1.0.2
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_AE_1_0_2)
                   .displayName ("AE Tax Data Document 1.0.2")
                   .deprecated ()
                   .addXSD (aXsds100)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "ae/xslt/peppol-ae-tdd-1.0.2.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // TDD AE 1.0.3
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_AE_1_0_3)
                   .displayName ("AE Tax Data Document 1.0.3")
                   .deprecated ()
                   .addXSD (aXsds100)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "ae/xslt/peppol-ae-tdd-1.0.3.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // TDD AE 1.0.4
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_AE_1_0_4)
                   .displayName ("AE Tax Data Document 1.0.4")
                   .notDeprecated ()
                   .addXSD (aXsds100)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "ae/xslt/peppol-ae-tdd-1.0.4.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // TDD AE 1.0.5
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_AE_1_0_5)
                   .displayName ("AE Tax Data Document 1.0.5")
                   .notDeprecated ()
                   .addXSD (aXsds100)
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "ae/xslt/peppol-ae-tdd-1.0.5.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // OM
    {
      final MapBasedNamespaceContext aNsCtx = PeppolOMTDD10Marshaller.createNamespaceContext ();

      // 1.0.0
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_OM_1_0_0)
                   .displayName ("Peppol OM Tax Data Document 1.0.0")
                   .deprecated ()
                   .addXSD (PeppolOMTDD10Marshaller.getAllXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "om/1.0.0/peppol-om-tdd.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // 1.0.1
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_OM_1_0_1)
                   .displayName ("Peppol OM Tax Data Document 1.0.1")
                   .notDeprecated ()
                   .addXSD (PeppolOMTDD10Marshaller.getAllXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "om/1.0.1/peppol-om-tdd.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // 1.0.2
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_OM_1_0_2)
                   .displayName ("Peppol OM Tax Data Document 1.0.2")
                   .notDeprecated ()
                   .validFrom (TDD_OM_1_0_2_VALID_PER_UTC)
                   .addXSD (PeppolOMTDD10Marshaller.getAllXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "om/1.0.2/peppol-om-tdd.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // SK
    {
      // The XML Schema is identical in 1.0.0 and 1.1.0
      final MapBasedNamespaceContext aNsCtx = PeppolSKTDD100Marshaller.createNamespaceContext ();

      // 1.0.0
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_SK_1_0_0)
                   .displayName ("Peppol SK Tax Data Document 1.0.0")
                   .deprecated ()
                   .addXSD (PeppolSKTDD100Marshaller.getAllXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "sk/1.0.0/CEN-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "sk/1.0.0/PEPPOL-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "sk/1.0.0/Peppol-Slovak Republic-TDD.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // 1.1.0
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_SK_1_1_0)
                   .displayName ("Peppol SK Tax Data Document 1.1.0")
                   .notDeprecated ()
                   .addXSD (PeppolSKTDD100Marshaller.getAllXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "sk/1.1.0/CEN-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "sk/1.1.0/PEPPOL-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "sk/1.1.0/Peppol-Slovak Republic-TDD.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .registerInto (aRegistry);
    }

    // ViDA Pilot
    {
      // The XML namespace is identical in 1.0.0 and 1.1.0
      final MapBasedNamespaceContext aNsCtx = PeppolViDATDD110Marshaller.createNamespaceContext ();

      // 1.0.0
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_VIDA_1_0_0)
                   .displayName ("Peppol ViDA Pilot Tax Data Document 1.0.0")
                   .deprecated ()
                   .addXSD (PeppolViDATDD100Marshaller.getAllXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "vida/1.0.0/CEN-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "vida/1.0.0/PEPPOL-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "vida/1.0.0/Peppol-ViDA-TDD.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);

      // 1.1.0
      VesXmlBuilder.builder ()
                   .vesID (VID_OPENPEPPOL_TDD_VIDA_1_1_0)
                   .displayName ("Peppol ViDA Pilot Tax Data Document 1.1.0")
                   .notDeprecated ()
                   .addXSD (PeppolViDATDD110Marshaller.getAllXSDs ())
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "vida/1.1.0/CEN-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "vida/1.1.0/PEPPOL-EN16931-UBL.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.PHOXTROT,
                                                                 null))
                   .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource (BASE_PATH_SCH +
                                                                                        "vida/1.1.0/Peppol-ViDA-TDD.xslt",
                                                                                        _getCL ()), aNsCtx,
                                                                 PhiveRulesXsltProcessor.SAXON,
                                                                 null))
                   .registerInto (aRegistry);
    }
  }
}
