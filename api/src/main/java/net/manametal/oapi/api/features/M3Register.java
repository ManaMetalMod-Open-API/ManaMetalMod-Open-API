// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.features;

import com.google.common.annotations.Beta;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.ModContainer;
import net.manametal.oapi.api.api.IM3Potion;
import net.manametal.oapi.api.api.anno.ImplInternal;
import net.manametal.oapi.api.api.attributes.M3Quality;
import net.manametal.oapi.api.core.registries.Registries;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nonnull;
import java.util.Objects;

/**
 * 对象注册实用方法，这个使用类不是注册必要的内容，并且可能会在未来的版本被修改。
 *
 * @author Amaruq Illaujaq
 */
@Beta
public final class M3Register {
  private M3Register() {
  }

  /**
   * 设定物品品质星级（星数）。武器物品与盔甲物品无需注册，默认拥有未鉴定与可鉴定特征。任何没有品质的物品默认为垃圾（JUNK）。
   * <br />
   * 原版品质中，只有 {@link net.minecraft.item.EnumRarity#rare Rare } 与 {@link net.minecraft.item.EnumRarity#epic Epic} 会影响
   * M3 品质。
   *
   * @param quality 品质等级，从 JUNK(0 星）起算星数。
   * @param item    此处物品将全部拥有默认等级。
   */
  public static void addItemQuality(final M3Quality quality, final Item... item) {
    M3Register.checkAndGetRegisterTemp().ITEM_QUALITIES.register(quality, item);
  }

  /**
   * 注册 M3 药水效果。
   */
  @Nonnull
  public static IM3Potion addPotion(final IM3Potion potion) {
    Objects.requireNonNull(potion);
    assert Objects.nonNull(potion.getIcon());

    final ResourceLocation registerName =
      new ResourceLocation(potion.getIcon().getResourceDomain(), potion.getName());
    return Registries.POTION_EFFECTS.register(registerName, potion);
  }

  @Nonnull
  private static Registries.Temp checkAndGetRegisterTemp() {
    return Objects.requireNonNull(Registries.Temp.INSTANCE);
  }

  @ImplInternal
  public static String getModID() {
    final ModContainer container = Loader.instance().activeModContainer();
    return container.getModId();
  }
}
