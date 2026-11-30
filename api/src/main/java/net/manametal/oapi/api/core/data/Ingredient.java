// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.core.data;

import com.google.common.collect.ImmutableSet;
import net.manametal.oapi.api.features.Ingredients;
import net.minecraft.item.ItemStack;

import java.util.Collection;

/**
 * @author Amaruq Illaujaq
 */
public final class Ingredient {
  public ImmutableSet<ItemStack> items;

  private Ingredient(final ItemStack... items) {
    this.items = ImmutableSet.copyOf(items);
  }

  private Ingredient(final Collection<ItemStack> items) {
    this.items = ImmutableSet.copyOf(items);
  }

  public static Ingredient create(final Collection<ItemStack> items) {
    return new Ingredient(items);
  }

  public static Ingredient create(final ItemStack... items) {
    return new Ingredient(items);
  }

  public static Ingredient create(final Object... objs) {
    return Ingredients.getIngredient(objs);
  }
}
