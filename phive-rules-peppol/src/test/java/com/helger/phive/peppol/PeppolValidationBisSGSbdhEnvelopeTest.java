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
package com.helger.phive.peppol;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.junit.Test;

import com.helger.diagnostics.error.level.EErrorLevel;
import com.helger.diagnostics.error.list.ErrorList;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.file.SimpleFileIO;
import com.helger.phive.api.execute.ValidationExecutionManager;
import com.helger.phive.api.executorset.IValidationExecutorSet;
import com.helger.phive.api.result.ValidationResultList;
import com.helger.phive.peppol.mock.CTestFiles;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.phive.xml.source.ValidationSourceXML;
import com.helger.xml.serialize.read.DOMReader;

/**
 * Test class for class {@link PeppolValidationBisSGSbdhEnvelope} with documents that must fail.
 *
 * @author Philip Helger
 */
public final class PeppolValidationBisSGSbdhEnvelopeTest
{
  private static final String BASE_PATH = "src/test/resources/external/test-files/sg-peppol/2026.12/";
  private static final String SBDH_INVOICE = "sbdh/sbdh-SG INV example 02 - full valid invoice 1.xml";
  private static final String SBDH_CREDIT_NOTE = "sbdh/sbdh-SG CN example 01 - Credit Note.xml";
  private static final String CUSTOMER = "0195:SGUEN200254321Z";
  // The upstream Credit Note example uses other parties than the Invoice example
  private static final String SUPPLIER_CREDIT_NOTE = "0195:SGUENT08GA0028A";
  private static final String CUSTOMER_CREDIT_NOTE = "0195:SGUEN201012456C";

  @NonNull
  private static String _read (@NonNull final String sFilename)
  {
    final String ret = SimpleFileIO.getFileAsString (new File (BASE_PATH + sFilename), StandardCharsets.UTF_8);
    assertNotNull (sFilename, ret);
    return ret;
  }

  @NonNull
  private static ErrorList _validate (@NonNull final DVRCoordinate aVESID, @NonNull final String sXML)
  {
    final IValidationExecutorSet <IValidationSourceXML> aVES = CTestFiles.VES_REGISTRY.getOfID (aVESID);
    assertNotNull (aVES);
    final ValidationResultList aResults = ValidationExecutionManager.executeValidation (aVES,
                                                                                        ValidationSourceXML.create (null,
                                                                                                                    DOMReader.readXMLDOM (sXML)));
    // Contains warnings as well
    return aResults.getAllFailures ();
  }

  private static boolean _containsText (@NonNull final ErrorList aErrors, @NonNull final String sText)
  {
    return aErrors.containsAny (x -> x.getErrorText (Locale.US).contains (sText));
  }

  @Test
  public void testValid ()
  {
    ErrorList aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_INVOICE_2026_12, _read (SBDH_INVOICE));
    assertTrue (aErrors.toString (), aErrors.isEmpty ());

    aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_CREDIT_NOTE_2026_12, _read (SBDH_CREDIT_NOTE));
    assertTrue (aErrors.toString (), aErrors.isEmpty ());
  }

  @Test
  public void testReceiverMismatch ()
  {
    // Receiver is not the customer
    final String sXML = _read (SBDH_INVOICE).replace (">" + CUSTOMER + "</Identifier>",
                                                      ">0195:SGUEN299999999Z</Identifier>");
    final ErrorList aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_INVOICE_2026_12, sXML);
    assertEquals (aErrors.toString (), 1, aErrors.size ());
    assertTrue (aErrors.toString (), _containsText (aErrors, "[BR-SBDH-1]"));
    // The envelope rules are only warnings
    assertEquals (EErrorLevel.WARN, aErrors.getFirstOrNull ().getErrorLevel ());
  }

  @Test
  public void testSenderAndReceiverSwapped ()
  {
    final String sXML = _read (SBDH_CREDIT_NOTE).replace (">" + CUSTOMER_CREDIT_NOTE + "</Identifier>",
                                                          ">TMP</Identifier>")
                                                .replace (">" + SUPPLIER_CREDIT_NOTE + "</Identifier>",
                                                          ">" + CUSTOMER_CREDIT_NOTE + "</Identifier>")
                                                .replace (">TMP</Identifier>",
                                                          ">" + SUPPLIER_CREDIT_NOTE + "</Identifier>");
    final ErrorList aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_CREDIT_NOTE_2026_12, sXML);
    assertEquals (aErrors.toString (), 2, aErrors.size ());
    assertTrue (aErrors.toString (), _containsText (aErrors, "[BR-SBDH-1]"));
    assertTrue (aErrors.toString (), _containsText (aErrors, "[BR-SBDH-2]"));
  }

  @Test
  public void testIdentifierCaseAndWhitespace ()
  {
    // The identifiers are compared case-insensitively and leading/trailing whitespace is ignored
    final String sXML = _read (SBDH_INVOICE).replace (">" + CUSTOMER + "</Identifier>",
                                                      "> 0195:sguen200254321z </Identifier>");
    final ErrorList aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_INVOICE_2026_12, sXML);
    assertTrue (aErrors.toString (), aErrors.isEmpty ());
  }

  @Test
  public void testMissingEnvelope ()
  {
    // The business document is valid, but not enveloped
    final ErrorList aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_INVOICE_2026_12,
                                         _read ("SG INV example 02 - full valid invoice 1.xml"));
    assertTrue (aErrors.toString (), aErrors.isNotEmpty ());
  }

  @Test
  public void testWrongPayload ()
  {
    // A Credit Note inside the envelope, validated as Invoice
    final ErrorList aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_INVOICE_2026_12,
                                         _read (SBDH_CREDIT_NOTE));
    assertTrue (aErrors.toString (), _containsText (aErrors, "minimum number of result nodes"));
  }

  @Test
  public void testInvalidPayload ()
  {
    // Remove the mandatory IssueDate - the SG BIS rules of the payload must fire
    final String sXML = _read (SBDH_INVOICE).replaceFirst ("<cbc:IssueDate>[^<]*</cbc:IssueDate>", "");
    final ErrorList aErrors = _validate (PeppolValidationBisSGSbdhEnvelope.VID_SBDH_INVOICE_2026_12, sXML);
    assertTrue (aErrors.toString (), aErrors.containsAny (x -> x.getErrorLevel ().isGE (EErrorLevel.ERROR)));
  }
}
