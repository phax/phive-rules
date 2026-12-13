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
package com.helger.phive.peppol.logistics;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * Test class for class {@link CPhiveRulesPeppolLogisticsVersion}.
 *
 * @author Philip Helger
 */
public final class CPhiveRulesPeppolLogisticsVersionTest
{
  @Test
  public void testBasic ()
  {
    assertNotNull (CPhiveRulesPeppolLogisticsVersion.BUILD_VERSION);
    assertNotEquals ("undefined", CPhiveRulesPeppolLogisticsVersion.BUILD_VERSION);
    assertFalse (CPhiveRulesPeppolLogisticsVersion.BUILD_VERSION.contains ("${"));
    assertNotNull (CPhiveRulesPeppolLogisticsVersion.BUILD_TIMESTAMP);
    assertNotEquals ("undefined", CPhiveRulesPeppolLogisticsVersion.BUILD_TIMESTAMP);
    assertFalse (CPhiveRulesPeppolLogisticsVersion.BUILD_TIMESTAMP.contains ("${"));
  }
}
