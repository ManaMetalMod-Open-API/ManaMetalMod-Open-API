// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.features;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import net.manametal.oapi.api.core.data.Ingredient;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

/**
 * @author Amaruq Illaujaq
 */
public final class Ingredients {
  public static final Set<TypeRule> TYPES = ImmutableSet.of(
    new TypeRule<>(Item.class, obj -> Collections.singleton(new ItemStack(obj))),
    new TypeRule<>(Block.class, obj -> Collections.singleton(new ItemStack(obj))),
    new TypeRule<>(ItemStack.class, Collections::singleton),
    new TypeRule<>(String.class, obj -> ImmutableList.copyOf(OreDictionary.getOres(obj)))
  );

  @SuppressWarnings("unchecked")
  public static Ingredient getIngredient(final Object... objs) {
    final ImmutableSet.Builder<ItemStack> builder = ImmutableSet.builder();
    for (Object obj : objs) {
      final Collection<ItemStack> items = (Collection<ItemStack>) TYPES.stream()
        .filter(it -> it.isInstanceOf(obj))
        .findFirst()
        .orElseThrow(ClassCastException::new)
        .getItemStack(obj);
      builder.addAll(items);
    }
    return Ingredient.create(builder.build());
  }

  private static final class TypeRule<T> {
    private final Class<T> type;
    private final Function<T, Collection<ItemStack>> func;

    public TypeRule(final Class<T> type, final Function<T, Collection<ItemStack>> func) {
      this.type = type;
      this.func = func;
    }

    public boolean isInstanceOf(@Nonnull final Object obj) {
      Objects.requireNonNull(obj);
      return type.isInstance(obj);
    }

    @SuppressWarnings("unchecked")
    public Collection<ItemStack> getItemStack(@Nonnull final Object obj) {
      Objects.requireNonNull(obj);
      return this.func.apply((T) obj);
    }
  }
}
