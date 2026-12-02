// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.features;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.ModContainer;
import net.manametal.oapi.api.api.IM3Potion;
import net.manametal.oapi.api.core.registries.Registries;
import net.minecraft.util.ResourceLocation;

import java.util.Objects;

/**
 * @author Amaruq Illaujaq
 */
public final class M3Register {
  private M3Register() {
  }

  public static IM3Potion registerPotion(final IM3Potion potion) {
    Objects.requireNonNull(potion);
    assert Objects.nonNull(potion.getIcon());

    final ResourceLocation registerName =
      new ResourceLocation(potion.getIcon().getResourceDomain(), potion.getName());
    return Registries.POTION_EFFECTS.register(registerName, potion);
  }

  public static String getModID() {
    final ModContainer container = Loader.instance().activeModContainer();
    return container.getModId();
  }
}
