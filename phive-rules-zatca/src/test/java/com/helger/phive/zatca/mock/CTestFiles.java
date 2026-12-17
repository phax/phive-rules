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
package com.helger.phive.zatca.mock;

import static org.junit.Assert.assertTrue;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.phive.api.executorset.ValidationExecutorSetRegistry;
import com.helger.phive.api.mock.PhiveTestFile;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.phive.zatca.ZATCAValidation;

@Immutable
@SuppressWarnings ("deprecation")
public final class CTestFiles
{
  public static final ValidationExecutorSetRegistry <IValidationSourceXML> VES_REGISTRY = new ValidationExecutorSetRegistry <> ();
  static
  {
    ZATCAValidation.initZATCA (VES_REGISTRY);
  }

  private CTestFiles ()
  {}

  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <PhiveTestFile> getAllTestFiles ()
  {
    final ICommonsList <PhiveTestFile> ret = new CommonsArrayList <> ();
    for (final DVRCoordinate aESID : new DVRCoordinate [] { ZATCAValidation.VID_INVOICE_UBL_2_0_3,
                                                            ZATCAValidation.VID_INVOICE_UBL_2_3_8,
                                                            ZATCAValidation.VID_INVOICE_UBL_3_4_6,
                                                            ZATCAValidation.VID_INVOICE_UBL_3_4_9 })
      for (final IReadableResource aRes : getAllMatchingTestFiles (aESID))
      {
        assertTrue ("Not existing test file: " + aRes.getPath (), aRes.exists ());
        ret.add (PhiveTestFile.createGoodCase (aRes, aESID));
      }
    return ret;
  }

  @NonNull
  @ReturnsMutableCopy
  public static ICommonsList <? extends IReadableResource> getAllMatchingTestFiles (@NonNull final DVRCoordinate aVESID)
  {
    ValueEnforcer.notNull (aVESID, "VESID");

    final String sPrefix0 = "/external/test-files/";

    // 2.0.3
    if (ZATCAValidation.VID_INVOICE_UBL_2_0_3.equals (aVESID))
    {
      return new CommonsArrayList <> ();
    }

    // 2.3.8 & 3.0.8
    if (ZATCAValidation.VID_INVOICE_UBL_2_3_8.equals (aVESID))
    {
      final String sPrefix = sPrefix0 + "2.3.8/";
      return new CommonsArrayList <> (new String [] { "Simplified/Credit/Credit Note of a Simplified Tax Invoice.xml",
                                                      "Simplified/Credit/Simplified_Credit_Note.xml",
                                                      "Simplified/Debit/Simplified_Debit_Note.xml",
                                                      "Simplified/Invoice/Nominal supply invoice.xml",
                                                      "Simplified/Invoice/Simplified_Invoice.xml",
                                                      "Simplified/Invoice/Simplified Tax Invoice with Zero Rated Item.xml",
                                                      "Standard/Credit/Standard_Credit_Note.xml",
                                                      "Standard/Debit/Standard_Debit_Note.xml",
                                                      "Standard/Invoice/Advance Payment adjustments.xml",
                                                      "Standard/Invoice/Advance Payment adjustments with foreign currency invoice.xml",
                                                      "Standard/Invoice/Advance Payment adjustments with rate change scenarios.xml",
                                                      "Standard/Invoice/Exempt Tax Invoice.xml",
                                                      "Standard/Invoice/Export invoice.xml",
                                                      "Standard/Invoice/Out of Scope Standard Tax Invoice.xml",
                                                      "Standard/Invoice/Self-billing invoice.xml",
                                                      "Standard/Invoice/Standard_Invoice.xml",
                                                      // "Standard/Invoice/Standard Invoice with
                                                      // Document Level Charge.xml",
                                                      "Standard/Invoice/Standard Invoice with Payable Rounding Adjustment.xml",
                                                      "Standard/Invoice/Summary Invoice.xml",
                                                      "Standard/Invoice/Third party billing.xml",

      }, x -> new ClassPathResource (sPrefix + x));
    }

    // 3.4.6
    if (ZATCAValidation.VID_INVOICE_UBL_3_4_6.equals (aVESID))
    {
      final String sPrefix = sPrefix0 + "3.4.6/";
      return new CommonsArrayList <> (new String [] { "Simplified/Credit/Simplified_Credit_Note.xml",
                                                      "Simplified/Debit/Simplified_Debit_Note.xml",
                                                      "Simplified/Invoice/Nominal supply invoice.xml",
                                                      "Simplified/Invoice/Simplified_Invoice.xml",
                                                      "Simplified/Invoice/Simplified Tax Invoice with Zero Rated Item.xml",
                                                      "Standard/Credit/Standard_Credit_Note.xml",
                                                      "Standard/Debit/Standard_Debit_Note.xml",
                                                      "Standard/Invoice/Advance Payment adjustments.xml",
                                                      "Standard/Invoice/Advance Payment adjustments with foreign currency invoice.xml",
                                                      "Standard/Invoice/Advance Payment adjustments with rate change scenarios.xml",
                                                      "Standard/Invoice/Exempt Tax Invoice.xml",
                                                      "Standard/Invoice/Export invoice.xml",
                                                      "Standard/Invoice/Out of Scope Standard Tax Invoice.xml",
                                                      "Standard/Invoice/Self-billing invoice.xml",
                                                      "Standard/Invoice/Standard_Invoice.xml",
                                                      "Standard/Invoice/Standard Invoice with Document Level Charge.xml",
                                                      "Standard/Invoice/Standard Invoice with Payable Rounding Adjustment.xml",
                                                      "Standard/Invoice/Summary Invoice.xml",
                                                      "Standard/Invoice/Third party billing.xml",

      }, x -> new ClassPathResource (sPrefix + x));
    }

    // 3.4.9
    if (ZATCAValidation.VID_INVOICE_UBL_3_4_9.equals (aVESID))
    {
      final String sPrefix = sPrefix0 + "3.4.9/";
      return new CommonsArrayList <> (new String [] { "Simplified/Credit/Simplified_Credit_Note.xml",
                                                      "Simplified/Debit/Simplified_Debit_Note.xml",
                                                      "Simplified/Invoice/Nominal supply invoice.xml",
                                                      "Simplified/Invoice/Simplified_Invoice.xml",
                                                      "Simplified/Invoice/Simplified Tax Invoice with Zero Rated Item.xml",
                                                      "Standard/Credit/Standard_Credit_Note.xml",
                                                      "Standard/Debit/Standard_Debit_Note.xml",
                                                      "Standard/Invoice/Advance Payment adjustments.xml",
                                                      // Upstream sample error: BR-CO-14 (TaxAmount 1068.75 vs.
                                                      // 285) and BR-KSA-04 (IssueDate 2027-01-31)
                                                      // "Standard/Invoice/Advance Payment adjustments with
                                                      // foreign currency invoice.xml",
                                                      "Standard/Invoice/Advance Payment adjustments with rate change scenarios.xml",
                                                      "Standard/Invoice/Exempt Tax Invoice.xml",
                                                      "Standard/Invoice/Export invoice.xml",
                                                      "Standard/Invoice/Out of Scope Standard Tax Invoice.xml",
                                                      "Standard/Invoice/Self-billing invoice.xml",
                                                      // Upstream sample error: BR-KSA-31 (simplified invoice
                                                      // 0200001 with self-billing flag)
                                                      // "Standard/Invoice/Self-billing invoice_signed.xml",
                                                      "Standard/Invoice/Standard_Invoice.xml",
                                                      "Standard/Invoice/Standard Invoice with Document Level Charge.xml",
                                                      "Standard/Invoice/Standard Invoice with Payable Rounding Adjustment.xml",
                                                      "Standard/Invoice/Summary Invoice.xml",
                                                      "Standard/Invoice/Third party billing.xml",

      }, x -> new ClassPathResource (sPrefix + x));
    }
    throw new IllegalStateException ("Unsupported VESID " + aVESID);
  }
}
