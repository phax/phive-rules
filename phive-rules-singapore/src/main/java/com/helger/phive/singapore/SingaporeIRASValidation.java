/*
 * Copyright (C) 2026 Philip Helger (www.helger.com)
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
package com.helger.phive.singapore;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executor.IValidationExecutor;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.rules.shared.PhiveRulesXsltProcessor;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.partial.PartialContext;
import com.helger.phive.xml.partial.ValidationExecutorPartial;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.phive.xml.xsd.ValidationExecutorXSD;
import com.helger.sbdh.CSBDH;
import com.helger.ubl21.EUBL21DocumentType;
import com.helger.ubl21.UBL21Marshaller;
import com.helger.ubl21.UBL21NamespaceContext;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Singapore IRAS GST InvoiceNow validation configuration.
 * <p>
 * The Inland Revenue Authority of Singapore (IRAS) requires GST registered businesses to transmit
 * their invoice data to IRAS via the InvoiceNow (Peppol) network. The
 * <code>non_peppol_doc_validation</code> Schematron published by IRAS as part of the C5
 * accreditation resources contains the rules that such a data submission must satisfy.
 * <p>
 * The validated document is the complete SBDH envelope (<code>StandardBusinessDocument</code>) and
 * not the contained UBL document, because four of the rules (<code>IRASC5-001</code> to
 * <code>IRASC5-004</code>) have the SBDH header as their context. The payload is always a UBL 2.1
 * Invoice or Credit Note, but a single submission may carry more than one of them ("bulk"
 * submission) - and that is what the SBDH 1.3 XML Schema does not allow, because its
 * <code>StandardBusinessDocument</code> declares a single <code>xs:any</code>. The XML Schema layer
 * is therefore not applied to the envelope as a whole, but to its parts: the SBDH header and every
 * contained Invoice and Credit Note is validated separately via
 * {@link ValidationExecutorPartial}. That covers bulk submissions, needs no modified schema, and
 * additionally rejects an unwrapped UBL document, on which the Schematron alone would report
 * nothing at all.
 *
 * @author Philip Helger
 */
@Immutable
public final class SingaporeIRASValidation
{
  public static final String GROUP_ID = "sg.gov.iras";

  /**
   * IRAS GST InvoiceNow data submission, state of 2026-09-08. IRAS does not maintain a version
   * number in the Schematron itself - the title claims "v0.3.4" since January 2025 - so the date of
   * the last entry of the accompanying changelog is used as the version.
   */
  public static final DVRCoordinate VID_SG_IRAS_INVOICENOW_GST_2026_9_8 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                      "invoicenow-gst",
                                                                                                      "2026.9.8");

  /**
   * IRAS GST InvoiceNow data submission, state of 2026-12-07. The Schematron title now claims
   * "v0.4"; as before, the date of the last entry of the accompanying changelog is used as the
   * version.
   */
  public static final DVRCoordinate VID_SG_IRAS_INVOICENOW_GST_2026_12_7 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                       "invoicenow-gst",
                                                                                                       "2026.12.7");

  /**
   * IRAS GST InvoiceNow data submission, state of 2026-12-07, with a local fix of rule
   * <code>IRASC5-102</code>: upstream compares the SBDH Sender with the endpoint IDs of all
   * contained payloads at once, which is an XPath type error (XPTY0004) for a bulk submission with
   * more than one payload. The fixed rule is evaluated per payload. As <code>-ph1</code> sorts after
   * the plain version, this is what the pseudo version <code>latest</code> resolves to.
   */
  public static final DVRCoordinate VID_SG_IRAS_INVOICENOW_GST_2026_12_7_PH1 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                                           "invoicenow-gst",
                                                                                                           "2026.12.7-ph1");

  private SingaporeIRASValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return SingaporeIRASValidation.class.getClassLoader ();
  }

  /**
   * Register all standard Singapore IRAS validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initSingaporeIRAS (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    // The rules address the SBDH envelope as well as the contained UBL Invoice and Credit Note, so
    // the namespace context needs the prefixes of all three
    final MapBasedNamespaceContext aNSCtx = UBL21NamespaceContext.getInstance ().getClone ();
    aNSCtx.addMapping ("sh", CSBDH.SBDH_NS);
    aNSCtx.addMapping ("ubl", EUBL21DocumentType.INVOICE.getRootElementNamespaceURI ());
    aNSCtx.addMapping ("cn", EUBL21DocumentType.CREDIT_NOTE.getRootElementNamespaceURI ());

    // 2026.9.8
    {
      final String sPrefix = "/external/schematron/invoicenow-gst/2026.9.8/xslt/";

      final ICommonsList <IValidationExecutor <IValidationSourceXML>> aExecutors = new CommonsArrayList <> ();
      // The envelope must be present - this is what makes an unwrapped UBL document fail
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (new CommonsArrayList <> (CSBDH.SBDH_XSDS)),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/sh:StandardBusinessDocumentHeader",
                                                                              aNSCtx)
                                                                      .exactNodeCount (1)
                                                                      .build ()));
      // Every contained payload is validated on its own, so a bulk submission works
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (UBL21Marshaller.getAllInvoiceXSDs ()),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/ubl:Invoice",
                                                                              aNSCtx)
                                                                      .build ()));
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (UBL21Marshaller.getAllCreditNoteXSDs ()),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/cn:CreditNote",
                                                                              aNSCtx)
                                                                      .build ()));
      aExecutors.add (PhiveRulesHelper.createXslt2 (new ClassPathResource (sPrefix + "non_peppol_doc_validation.xslt",
                                                                           _getCL ()), aNSCtx,
                                                    PhiveRulesXsltProcessor.PHOXTROT,
                                                    null));

      VesXmlBuilder.builder ()
                   .vesID (VID_SG_IRAS_INVOICENOW_GST_2026_9_8)
                   .displayNamePrefix ("Singapore IRAS GST InvoiceNow data submission ")
                   .notDeprecated ()
                   .addExecutorsManually (aExecutors)
                   .registerInto (aRegistry);
    }

    // 2026.12.7
    {
      final String sPrefix = "/external/schematron/invoicenow-gst/2026.12.7/xslt/";

      final ICommonsList <IValidationExecutor <IValidationSourceXML>> aExecutors = new CommonsArrayList <> ();
      // The envelope must be present - this is what makes an unwrapped UBL document fail
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (new CommonsArrayList <> (CSBDH.SBDH_XSDS)),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/sh:StandardBusinessDocumentHeader",
                                                                              aNSCtx)
                                                                      .exactNodeCount (1)
                                                                      .build ()));
      // Every contained payload is validated on its own, so a bulk submission works
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (UBL21Marshaller.getAllInvoiceXSDs ()),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/ubl:Invoice",
                                                                              aNSCtx)
                                                                      .build ()));
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (UBL21Marshaller.getAllCreditNoteXSDs ()),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/cn:CreditNote",
                                                                              aNSCtx)
                                                                      .build ()));
      aExecutors.add (PhiveRulesHelper.createXslt2 (new ClassPathResource (sPrefix + "non_peppol_doc_validation.xslt",
                                                                           _getCL ()), aNSCtx,
                                                    PhiveRulesXsltProcessor.PHOXTROT,
                                                    null));

      VesXmlBuilder.builder ()
                   .vesID (VID_SG_IRAS_INVOICENOW_GST_2026_12_7)
                   .displayNamePrefix ("Singapore IRAS GST InvoiceNow data submission ")
                   .notDeprecated ()
                   .addExecutorsManually (aExecutors)
                   .registerInto (aRegistry);
    }

    // 2026.12.7-ph1 - with a fixed IRASC5-102 for bulk submissions
    {
      final String sPrefix = "/external/schematron/invoicenow-gst/2026.12.7-ph1/xslt/";

      final ICommonsList <IValidationExecutor <IValidationSourceXML>> aExecutors = new CommonsArrayList <> ();
      // The envelope must be present - this is what makes an unwrapped UBL document fail
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (new CommonsArrayList <> (CSBDH.SBDH_XSDS)),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/sh:StandardBusinessDocumentHeader",
                                                                              aNSCtx)
                                                                      .exactNodeCount (1)
                                                                      .build ()));
      // Every contained payload is validated on its own, so a bulk submission works
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (UBL21Marshaller.getAllInvoiceXSDs ()),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/ubl:Invoice",
                                                                              aNSCtx)
                                                                      .build ()));
      aExecutors.add (ValidationExecutorPartial.create (ValidationExecutorXSD.create (UBL21Marshaller.getAllCreditNoteXSDs ()),
                                                        PartialContext.builder ()
                                                                      .xpath ("/sh:StandardBusinessDocument/cn:CreditNote",
                                                                              aNSCtx)
                                                                      .build ()));
      aExecutors.add (PhiveRulesHelper.createXslt2 (new ClassPathResource (sPrefix + "non_peppol_doc_validation.xslt",
                                                                           _getCL ()), aNSCtx,
                                                    PhiveRulesXsltProcessor.PHOXTROT,
                                                    null));

      VesXmlBuilder.builder ()
                   .vesID (VID_SG_IRAS_INVOICENOW_GST_2026_12_7_PH1)
                   .displayNamePrefix ("Singapore IRAS GST InvoiceNow data submission ")
                   .notDeprecated ()
                   .addExecutorsManually (aExecutors)
                   .registerInto (aRegistry);
    }
  }
}
