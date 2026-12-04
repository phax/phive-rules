/*
 * Copyright (C) 2021-2026 Philip Helger (www.helger.com)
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
package com.helger.phive.setu;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.diver.api.coord.DVRCoordinate;
import com.helger.io.resource.ClassPathResource;
import com.helger.io.resource.IReadableResource;
import com.helger.phive.api.executorset.IValidationExecutorSetRegistry;
import com.helger.phive.rules.shared.DVRHelper;
import com.helger.phive.rules.shared.PhiveRulesHelper;
import com.helger.phive.xml.executorset.VesXmlBuilder;
import com.helger.phive.xml.schematron.ValidationExecutorSchematron;
import com.helger.phive.xml.source.IValidationSourceXML;
import com.helger.schematron.api.xslt.processor.ISchematronXsltProcessor;
import com.helger.schematron.phoxtrot.PhoxtrotXsltProcessor;
import com.helger.schematron.saxon.SaxonXsltProcessor;
import com.helger.xml.namespace.MapBasedNamespaceContext;
import com.helger.xsds.xml.CXML_XSD;

/**
 * Generic ISDOC validation configuration
 *
 * @author Philip Helger
 */
@Immutable
public final class SETUValidation
{
  /** The XSLT processor for rules that are executed faster with Saxon */
  private static final ISchematronXsltProcessor XSLT_SAXON = new SaxonXsltProcessor ();
  /** The XSLT processor for rules that are executed faster with phoxtrot (or that Saxon cannot compile) */
  private static final ISchematronXsltProcessor XSLT_PHOXTROT = new PhoxtrotXsltProcessor ();

  public static final String GROUP_ID = "nl.setu";

  // V1.4
  public static final DVRCoordinate VID_SETU_ASSIGNMENT_14 = DVRHelper.createCoordinate (GROUP_ID, "assignment", "1.4");
  public static final DVRCoordinate VID_SETU_HUMAN_RESOURCE_14 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "human-resource",
                                                                                             "1.4");
  public static final DVRCoordinate VID_SETU_STAFFING_ORDER_14 = DVRHelper.createCoordinate (GROUP_ID,
                                                                                             "staffing-order",
                                                                                             "1.4");
  @Deprecated (forRemoval = false)
  public static final DVRCoordinate VID_SETU_TIMECARD_14 = DVRHelper.createCoordinate (GROUP_ID, "timecard", "1.4");

  // V1.4.2
  public static final DVRCoordinate VID_SETU_TIMECARD_142 = DVRHelper.createCoordinate (GROUP_ID, "timecard", "1.4.2");

  /**
   * @deprecated Use {@link #VID_SETU_TIMECARD_14} instead
   */
  @Deprecated (forRemoval = true, since = "4.0.1")
  public static final DVRCoordinate VID_TIMECARD_14 = VID_SETU_TIMECARD_14;

  private SETUValidation ()
  {}

  @NonNull
  private static ClassLoader _getCL ()
  {
    return SETUValidation.class.getClassLoader ();
  }

  private static final MapBasedNamespaceContext NS_CTX = new MapBasedNamespaceContext ();
  static
  {
    NS_CTX.setDefaultNamespaceURI ("http://ns.hr-xml.org/2007-04-15");
  }

  @NonNull
  private static ValidationExecutorSchematron _createXSLT (@NonNull final IReadableResource aRes,
                                                           @NonNull final ISchematronXsltProcessor aXsltProcessor)
  {
    return PhiveRulesHelper.createXslt2 (aRes, NS_CTX.getClone (), aXsltProcessor, null);
  }

  /**
   * Register all standard SETU validation execution sets to the provided registry.
   *
   * @param aRegistry
   *        The registry to add the artefacts. May not be <code>null</code>.
   */
  public static void initSETU (@NonNull final IValidationExecutorSetRegistry <IValidationSourceXML> aRegistry)
  {
    ValueEnforcer.notNull (aRegistry, "Registry");

    final String sPrefixXSD = "/external/schemas/";
    final String sPrefixSCH = "/external/schematron/setu/";

    // V1.4
    VesXmlBuilder.builder ()
                 .vesID (VID_SETU_ASSIGNMENT_14)
                 .displayNamePrefix ("SETU Assignment ")
                 .notDeprecated ()
                 .addXSD (CXML_XSD.getXSDResource (),
                          new ClassPathResource (sPrefixXSD + "setu/schemas/2020-01/AssignmentAdditionalNL.xsd",
                                                 _getCL ()),
                          new ClassPathResource (sPrefixXSD + "hr-xml/SIDES/Assignment.xsd", _getCL ()))
                 .addSchematron (_createXSLT (new ClassPathResource (sPrefixSCH +
                                                                     "1.4/xslt/Assignment-v1.4-Assignment.xslt",
                                                                     _getCL ()),
                                              XSLT_SAXON))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_SETU_HUMAN_RESOURCE_14)
                 .displayNamePrefix ("SETU Human Resource ")
                 .notDeprecated ()
                 .addXSD (CXML_XSD.getXSDResource (),
                          new ClassPathResource (sPrefixXSD + "setu/schemas/2020-01/HumanResourceAdditionalNL.xsd",
                                                 _getCL ()),
                          new ClassPathResource (sPrefixXSD + "hr-xml/SIDES/HumanResource.xsd", _getCL ()))
                 .addSchematron (_createXSLT (new ClassPathResource (sPrefixSCH +
                                                                     "1.4/xslt/OrderingAndSelection-v1.4-HumanResource.xslt",
                                                                     _getCL ()),
                                              XSLT_PHOXTROT))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_SETU_STAFFING_ORDER_14)
                 .displayNamePrefix ("SETU Staffing Order ")
                 .notDeprecated ()
                 .addXSD (CXML_XSD.getXSDResource (),
                          new ClassPathResource (sPrefixXSD + "setu/schemas/2020-01/StaffingOrderAdditionalNL.xsd",
                                                 _getCL ()),
                          new ClassPathResource (sPrefixXSD + "hr-xml/SIDES/StaffingOrder.xsd", _getCL ()))
                 .addSchematron (_createXSLT (new ClassPathResource (sPrefixSCH +
                                                                     "1.4/xslt/OrderingAndSelection-v1.4-StaffingOrder.xslt",
                                                                     _getCL ()),
                                              XSLT_SAXON))
                 .registerInto (aRegistry);
    VesXmlBuilder.builder ()
                 .vesID (VID_SETU_TIMECARD_14)
                 .displayNamePrefix ("SETU Timcard ")
                 .deprecated ()
                 .addXSD (CXML_XSD.getXSDResource (),
                          new ClassPathResource (sPrefixXSD + "hr-xml/SIDES/TimeCardAdditionalData.xsd", _getCL ()),
                          new ClassPathResource (sPrefixXSD + "hr-xml/TimeCard/TimeCard.xsd", _getCL ()))
                 .addSchematron (_createXSLT (new ClassPathResource (sPrefixSCH + "1.4/xslt/RTE-v1.4-TimeCard.xslt",
                                                                     _getCL ()),
                                              XSLT_SAXON))
                 .registerInto (aRegistry);

    // V1.4.2
    VesXmlBuilder.builder ()
                 .vesID (VID_SETU_TIMECARD_142)
                 .displayNamePrefix ("SETU Timecard ")
                 .notDeprecated ()
                 .addXSD (CXML_XSD.getXSDResource (),
                          new ClassPathResource (sPrefixXSD + "hr-xml/SIDES/TimeCardAdditionalData.xsd", _getCL ()),
                          new ClassPathResource (sPrefixXSD + "hr-xml/TimeCard/TimeCard.xsd", _getCL ()))
                 .addSchematron (_createXSLT (new ClassPathResource (sPrefixSCH + "1.4.2/xslt/RTE-v1.4-TimeCard.xslt",
                                                                     _getCL ()),
                                              XSLT_SAXON))
                 .registerInto (aRegistry);
  }
}
