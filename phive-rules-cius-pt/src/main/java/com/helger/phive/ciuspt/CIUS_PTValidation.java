/*
 * Copyright (C) 2020-2026 Philip Helger (www.helger.com)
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
package com.helger.phive.ciuspt;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.schematron.api.xslt.processor.ISchematronXsltProcessor;
import com.helger.schematron.phoxtrot.PhoxtrotXsltProcessor;
import com.helger.ubl21.UBL21Marshaller;

/**
 * Generic CIUS-PT validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class CIUS_PTValidation
{
  /** The XSLT processor for rules that are executed faster with phoxtrot (or that Saxon cannot compile) */
  private static final ISchematronXsltProcessor XSLT_PHOXTROT = new PhoxtrotXsltProcessor ();

  public static final String GROUP_ID = "pt.gov.espap.cius-pt";

  // Version 2.0.0
  @Deprecated
  public static final DVRCoordinate VID_CIUS_PT_UBL_CREDITNOTE_200 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "ubl-creditnote",
                                                                                                 "2.0.0");
  @Deprecated
  public static final DVRCoordinate VID_CIUS_PT_UBL_INVOICE_200 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                              "ubl-invoice",
                                                                                              "2.0.0");
  /**
   * @deprecated Use {@link #VID_CIUS_PT_UBL_CREDITNOTE_200} instead
   */
  @Deprecated
  public static final DVRCoordinate VID_TEAPPS_UBL_CREDITNOTE_200 = VID_CIUS_PT_UBL_CREDITNOTE_200;
  /**
   * @deprecated Use {@link #VID_CIUS_PT_UBL_INVOICE_200} instead
   */
  @Deprecated
  public static final DVRCoordinate VID_TEAPPS_UBL_INVOICE_200 = VID_CIUS_PT_UBL_INVOICE_200;

  // Version 2.1.1
  public static final DVRCoordinate VID_CIUS_PT_UBL_CREDITNOTE_211 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                 "ubl-creditnote",
                                                                                                 "2.1.1");
  public static final DVRCoordinate VID_CIUS_PT_UBL_INVOICE_211 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                              "ubl-invoice",
                                                                                              "2.1.1");

  private CIUS_PTValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return CIUS_PTValidation.class.getClassLoader ();
  }

  /**
   * Register all standard CIUS-PT validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initCIUS_PT (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    // V2.0.0 containing the underlying EN rules
    {
      final ClassPathResource RES_200 = new ClassPathResource ("/external/schematron/2.0.0/urn_feap.gov.pt_CIUS-PT_2.0.0.xslt",
                                                               _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CIUS_PT_UBL_CREDITNOTE_200)
                   .displayNamePrefix ("CIUS-PT UBL Credit Note ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (RES_200,
                                                                         XSLT_PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_CIUS_PT_UBL_INVOICE_200)
                   .displayNamePrefix ("CIUS-PT UBL Invoice ")
                   .deprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (RES_200,
                                                                         XSLT_PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }

    // V2.1.1 containing the underlying EN rules
    {
      final ClassPathResource RES_211 = new ClassPathResource ("/external/schematron/2.1.1/urn_feap.gov.pt_CIUS-PT_2.1.1.xslt",
                                                               _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_CIUS_PT_UBL_CREDITNOTE_211)
                   .displayNamePrefix ("CIUS-PT UBL Credit Note ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllCreditNoteXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (RES_211,
                                                                         XSLT_PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_CIUS_PT_UBL_INVOICE_211)
                   .displayNamePrefix ("CIUS-PT UBL Invoice ")
                   .notDeprecated ()
                   .addXSD (UBL21Marshaller.getAllInvoiceXSDs ())
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (RES_211,
                                                                         XSLT_PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
  }
}
