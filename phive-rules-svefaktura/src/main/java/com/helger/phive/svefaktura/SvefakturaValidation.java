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
package com.helger.phive.svefaktura;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.schematron.api.xslt.processor.ISchematronXsltProcessor;
import com.helger.schematron.saxon.SaxonXsltProcessor;
import com.helger.xml.namespace.IIterableNamespaceContext;
import com.helger.xml.namespace.MapBasedNamespaceContext;

/**
 * Generic Svefaktura validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class SvefakturaValidation
{
  /** The XSLT processor for rules that are executed faster with Saxon */
  private static final ISchematronXsltProcessor XSLT_SAXON = new SaxonXsltProcessor ();

  public static final String GROUP_ID = "se.sfti";

  public static final DVRCoordinate VID_SVEFAKTURA_10 = DVRHelper.createCoordinate (GROUP_ID, "svefaktura", "1.0");
  public static final DVRCoordinate VID_OBJECT_ENVELOPE_10 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                         "object-envelope",
                                                                                         "1.0");

  private SvefakturaValidation ()
  {}

  private static final IIterableNamespaceContext NS_CTX = new MapBasedNamespaceContext ().addMapping ("bi",
                                                                                                      "urn:sfti:documents:BasicInvoice:1:0")
                                                                                         .addMapping ("oe",
                                                                                                      "urn:sfti:documents:ObjectEnvelope:1:0")
                                                                                         .addMapping ("ccts",
                                                                                                      "urn:oasis:names:tc:ubl:CoreComponentParameters:1:0")
                                                                                         .addMapping ("cac",
                                                                                                      "urn:oasis:names:tc:ubl:CommonAggregateComponents:1:0")
                                                                                         .addMapping ("cbc",
                                                                                                      "urn:oasis:names:tc:ubl:CommonBasicComponents:1:0")
                                                                                         .addMapping ("scac",
                                                                                                      "urn:sfti:CommonAggregateComponents:1:0")
                                                                                         .addMapping ("ud",
                                                                                                      "urn:oasis:names:tc:ubl:UnspecializedDatatypes:1:0")
                                                                                         .addMapping ("sd",
                                                                                                      "urn:oasis:names:tc:ubl:SpecializedDatatypes:1:0")
                                                                                         .addMapping ("cur",
                                                                                                      "urn:oasis:names:tc:ubl:codelist:CurrencyCode:1:0");

  @NonNull
  private static ClassLoader _getCL ()
  {
    return SvefakturaValidation.class.getClassLoader ();
  }

  /**
   * Register all standard Svefaktura validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initSvefaktura (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    VesXmlBuilder.builder ()
                 .vesID (VID_SVEFAKTURA_10)
                 .displayNamePrefix ("SvefakturaXML ")
                 .notDeprecated ()
                 .addXSD (new ClassPathResource ("/external/schemas/1.0/maindoc/SFTI-BasicInvoice-1.0.xsd", _getCL ()))
                 .addSchematron (PhiveRulesHelper.createXslt2 (new ClassPathResource ("/external/schemas/1.0/svenfaktura-1.0-sch.xslt",
                                                                                      _getCL ()), NS_CTX,
                                                               XSLT_SAXON,
                                                               null))
                 .registerInto (aRegistry);

    // No Schematrons here
    VesXmlBuilder.builder ()
                 .vesID (VID_OBJECT_ENVELOPE_10)
                 .displayNamePrefix ("SvefakturaXML ObjectEnvelope ")
                 .notDeprecated ()
                 .addXSD (new ClassPathResource ("/external/schemas/1.0/maindoc/SFTI-ObjectEnvelope-1.0.xsd",
                                                 _getCL ()))
                 .registerInto (aRegistry);
  }
}
