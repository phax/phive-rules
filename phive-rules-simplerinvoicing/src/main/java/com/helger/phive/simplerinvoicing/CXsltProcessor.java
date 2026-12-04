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
package com.helger.phive.simplerinvoicing;

import com.helger.annotation.concurrent.Immutable;
import com.helger.schematron.api.xslt.processor.ISchematronXsltProcessor;
import com.helger.schematron.phoxtrot.PhoxtrotXsltProcessor;
import com.helger.schematron.saxon.SaxonXsltProcessor;

/**
 * The XSLT processors shared by all rule sets of this module. The processors are immutable, so one
 * instance each is enough.
 *
 * @author Philip Helger
 * @since 5.0.0
 */
@Immutable
final class CXsltProcessor
{
  /** The XSLT processor for rules that are executed faster with Saxon */
  static final ISchematronXsltProcessor SAXON = new SaxonXsltProcessor ();
  /** The XSLT processor for rules that are executed faster with phoxtrot (or that Saxon cannot compile) */
  static final ISchematronXsltProcessor PHOXTROT = new PhoxtrotXsltProcessor ();

  private CXsltProcessor ()
  {}
}
