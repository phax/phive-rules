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
package com.helger.phive.zatca;

import java.time.ZoneId;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.ubl21.UBL21Marshaller;

/**
 * Saudi Arabian ZATCA validation configuration. It is based on a custom build of the EN16931
 * validation artefacts.
 *
 * @author Philip Helger
 */
@Immutable
public final class ZATCAValidation
{
  /** The time zone for the current date in the rules (e.g. issue date not in the future) */
  public static final ZoneId TIME_ZONE_SA = ZoneId.of ("Asia/Riyadh");

  public static final String GROUP_ID = "sa.zatca";

  // v2.0.3
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_INVOICE_UBL_2_0_3 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                        "ubl-invoice",
                                                                                        "2.0.3");

  // v2.3.8
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_INVOICE_UBL_2_3_8 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                        "ubl-invoice",
                                                                                        "2.3.8");

  // v3.4.6
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_INVOICE_UBL_3_4_6 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                        "ubl-invoice",
                                                                                        "3.4.6");

  // v3.4.9
  public static final DVRCoordinate VID_INVOICE_UBL_3_4_9 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                        "ubl-invoice",
                                                                                        "3.4.9");

  private ZATCAValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return ZATCAValidation.class.getClassLoader ();
  }

  /**
   * Register all standard ZATCA validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initZATCA (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final String sPrefix = "/external/schematron/";

    // SDK 2.0.3
    {
      final String sPath = sPrefix + "2.0.3/";
      VesXmlBuilder.builder ()
                   .vesID (VID_INVOICE_UBL_2_0_3)
                   .displayName ("ZATCA/FATOORA Invoice (SDK 2.0.3)")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "CEN-EN16931-UBL.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         TIME_ZONE_SA))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "20210819_ZATCA_E-invoice_Validation_Rules.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         TIME_ZONE_SA))
                   .registerInto (aRegistry);
    }

    // SDK 2.3.8
    {
      final String sPath = sPrefix + "2.3.8/";
      VesXmlBuilder.builder ()
                   .vesID (VID_INVOICE_UBL_2_3_8)
                   .displayName ("ZATCA/FATOORA Invoice (SDK 2.3.8)")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "CEN-EN16931-UBL.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         TIME_ZONE_SA))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "20210819_ZATCA_E-invoice_Validation_Rules.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.SAXON,
                                                                         TIME_ZONE_SA))
                   .registerInto (aRegistry);
    }

    // SDK 3.4.6
    {
      final String sPath = sPrefix + "3.4.6/";
      VesXmlBuilder.builder ()
                   .vesID (VID_INVOICE_UBL_3_4_6)
                   .displayName ("ZATCA/FATOORA Invoice (SDK 3.4.6)")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "CEN-EN16931-UBL.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         TIME_ZONE_SA))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "20210819_ZATCA_E-invoice_Validation_Rules.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         TIME_ZONE_SA))
                   .registerInto (aRegistry);
    }

    // SDK 3.4.9
    {
      final String sPath = sPrefix + "3.4.9/";
      VesXmlBuilder.builder ()
                   .vesID (VID_INVOICE_UBL_3_4_9)
                   .displayName ("ZATCA/FATOORA Invoice (SDK 3.4.9)")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "CEN-EN16931-UBL.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         TIME_ZONE_SA))
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (new ClassPathResource (sPath +
                                                                                                "20210819_ZATCA_E-invoice_Validation_Rules.xsl",
                                                                                                _getCL ()),
                                                                         PhiveRulesXsltProcessor.PHOXTROT,
                                                                         TIME_ZONE_SA))
                   .registerInto (aRegistry);
    }
  }
}
