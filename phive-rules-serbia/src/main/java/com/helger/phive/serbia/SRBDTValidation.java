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
package com.helger.phive.serbia;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.en16931.EN16931Validation;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesUBLHelper;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.schematron.api.xslt.processor.ISchematronXsltProcessor;
import com.helger.schematron.phoxtrot.PhoxtrotXsltProcessor;

/**
 * Serbian SEF (Sistem Elektronskih Faktura) SRBDT validation configuration. The rules implement the
 * EN 16931 CIUS and Extension for domestic trade in the Republic of Serbia as defined by the
 * Ministry of Finance:
 * <ul>
 * <li><code>urn:cen.eu:en16931:2017#compliant#urn:mfin.gov.rs:srbdt:2022</code></li>
 * <li><code>urn:cen.eu:en16931:2017#compliant#urn:mfin.gov.rs:srbdt:2022#conformant#urn:mfin.gov.rs:srbdtext:2022</code></li>
 * </ul>
 * The validation artefacts are taken from https://github.com/vasiljevic/en16931-srbdt-va
 *
 * @author Philip Helger
 */
@Immutable
public final class SRBDTValidation
{
  /** The XSLT processor for rules that are executed faster with phoxtrot (or that Saxon cannot compile) */
  private static final ISchematronXsltProcessor XSLT_PHOXTROT = new PhoxtrotXsltProcessor ();

  public static final String GROUP_ID = "rs.gov.mfin.srbdt";

  // Version 1.0.0 referencing v1.3.8 of the EN rules
  public static final DVRCoordinate VID_SRBDT_UBL_CREDITNOTE_100 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                               "ubl-creditnote",
                                                                                               "1.0.0");
  public static final DVRCoordinate VID_SRBDT_UBL_INVOICE_100 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                            "ubl-invoice",
                                                                                            "1.0.0");

  private SRBDTValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return SRBDTValidation.class.getClassLoader ();
  }

  /**
   * @return A list of all prerequisite validation execution set coordinates that must already be
   *         registered before {@link #initSRBDT(IValidationExecutorSetRegistry)} is called. Shares
   *         the same data basis as the initialization method. Never <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <DVRCoordinate> getAllPrerequisites ()
  {
    return new CommonsArrayList <> (EN16931Validation.VID_UBL_CREDIT_NOTE_138, EN16931Validation.VID_UBL_INVOICE_138);
  }

  /**
   * Register all standard Serbian SRBDT validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  @SuppressWarnings ("deprecation")
  public static void initSRBDT (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final IValidationExecutorSet <IValidationSourceXML> aVESUBLCreditNote_1_3_8 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                                 EN16931Validation.VID_UBL_CREDIT_NOTE_138);
    final IValidationExecutorSet <IValidationSourceXML> aVESUBLInvoice_1_3_8 = PhiveRulesHelper.requireVESID (aRegistry,
                                                                                                              EN16931Validation.VID_UBL_INVOICE_138);

    // V1.0.0 referencing v1.3.8 of the EN rules
    {
      final ClassPathResource aXslt = new ClassPathResource ("/external/schematron/1.0.0/EN16931-UBL-srbdt-validation.xslt",
                                                             _getCL ());
      VesXmlBuilder.builder ()
                   .vesID (VID_SRBDT_UBL_CREDITNOTE_100)
                   .displayNamePrefix ("Serbia SRBDT UBL Credit Note ")
                   .basedOn (aVESUBLCreditNote_1_3_8)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         XSLT_PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
      VesXmlBuilder.builder ()
                   .vesID (VID_SRBDT_UBL_INVOICE_100)
                   .displayNamePrefix ("Serbia SRBDT UBL Invoice ")
                   .basedOn (aVESUBLInvoice_1_3_8)
                   .addSchematron (PhiveRulesUBLHelper.createXslt2Ubl21 (aXslt,
                                                                         XSLT_PHOXTROT,
                                                                         null))
                   .registerInto (aRegistry);
    }
  }
}
