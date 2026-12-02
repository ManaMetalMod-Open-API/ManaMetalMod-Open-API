// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.api;

import net.manametal.oapi.api.api.impl.IEffectHelper;
import net.manametal.oapi.api.api.impl.IM3InstanceEffect;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * @author Amaruq Illaujaq
 */
public interface IM3Potion {
  /**
   * 药水效果名称。此名称将会影响本地化文件的名称。
   * <p/>
   * eg: Name=MyPotionExample, Unlocal Key=potion.mana.MyPotionExample
   */
  @Nonnull
  String getName();

  /**
   * 药水效果贴图。
   *
   * @apiNote 由 M3 原生效果的再实现或是通过 {@link  IEffectHelper#getEffectByName }获取的效果没有此实现，永远返回 null。
   * @implNote 如果实现者在此提供了 null 将直接使用 NO_TEXTURE 贴图取代（黑紫）。
   */
  @Nullable
  ResourceLocation getIcon();

  /**
   * 每 tick 实现。
   *
   * @apiNote 此方法为实现可选项，可能为空方法体，由实现层请求处理。
   */
  default void tick(final EntityPlayer pPlayer, final IM3InstanceEffect pEffect) {
  }
}
