// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.features;

import com.google.common.annotations.Beta;
import net.manametal.oapi.api.api.anno.ImplProxy;
import net.manametal.oapi.api.api.impl.IAbilityStateModifier;
import net.manametal.oapi.api.api.impl.IEffectHelper;


/**
 * @author Amaruq Illaujaq
 */
@Beta
public final class M3DataBridge {
  @ImplProxy
  public static IEffectHelper EFFECT_HELPER = null;

  @Beta
  @ImplProxy
  public static IAbilityStateModifier ABILITY_MODIFIER;


  private M3DataBridge() {
  }
}
