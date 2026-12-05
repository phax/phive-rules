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
package com.helger.phive.peppol.pint;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.helger.base.string.StringImplode;
import com.helger.collection.commons.ICommonsList;
import com.helger.phive.peppol.pint.mock.CTestFiles;
import com.helger.phive.rules.shared.PhiveRulesTestHelper;

/**
 * Test class for class {@link PeppolValidationPint}.
 *
 * @author Philip Helger
 */
public final class PeppolPintValidationTest
{
  @Test
  public void testRegistrationNotEmpty ()
  {
    assertTrue (CTestFiles.VES_REGISTRY.getAll ().isNotEmpty ());
  }

  @Test
  public void testFilesExist ()
  {
    final ICommonsList <String> aFailures = PhiveRulesTestHelper.getAllMissingRuleResources (CTestFiles.VES_REGISTRY);
    assertTrue (StringImplode.getImploded ('\n', aFailures), aFailures.isEmpty ());
  }

  @Test
  public void testSchematronsValid ()
  {
    final ICommonsList <String> aFailures = PhiveRulesTestHelper.getAllIncorrectRuleResources (CTestFiles.VES_REGISTRY);
    assertTrue (StringImplode.getImploded ('\n', aFailures), aFailures.isEmpty ());
  }
}
