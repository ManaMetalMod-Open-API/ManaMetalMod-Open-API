// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.core.registries;

import net.manametal.oapi.api.api.IM3Potion;
import net.manametal.oapi.api.api.IM3Recipe;
import net.manametal.oapi.api.api.anno.ImplInternal;
import net.manametal.oapi.api.api.attributes.M3Quality;
import net.manametal.oapi.api.features.M3APISetupEvent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import javax.annotation.CheckForNull;

/**
 * @author Amaruq Illaujaq
 */
public final class Registries {

  public static final DeferredRegister<IM3Potion> POTION_EFFECTS = new DeferredRegister<>("M3PotionEffect");


  /**
   * 临时注册器，此处的注册表均为一次性类型。在
   * {@link M3APISetupEvent.Stop M3APISetupEvent.Stop} 广播之后会被销毁。
   */
  public static final class Temp {
    @CheckForNull
    public static Temp INSTANCE = new Temp();

    public final CollectionRegister<IM3Recipe> MANA_CRAFTED_RECIPE = CollectionRegister.create();
    public final CollectionRegister<ItemStack> MANA_CRAFTED_REMOVE = CollectionRegister.create();

    public final MultiObjRegister<M3Quality, Item> ITEM_QUALITIES = MultiObjRegister.create();

    @ImplInternal
    public void remove() {
      INSTANCE = null;
    }
  }

}
