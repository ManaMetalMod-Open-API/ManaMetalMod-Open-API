// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.core.registries;

import net.manametal.oapi.api.api.IM3Recipe;

import javax.annotation.CheckForNull;

/**
 * @author Amaruq Illaujaq
 */
public final class Registries {


  public static final class Temp {
    @CheckForNull
    public static Temp INSTANCE = new Temp();

    public final DeferredRegister<IM3Recipe> MANA_CRAFTED_RECIPE = DeferredRegister.create("ManaTableRecipe");

    public void remove() {
      INSTANCE = null;
    }
  }

}
