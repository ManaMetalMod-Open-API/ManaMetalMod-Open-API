// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.api.impl;

import com.google.common.collect.ImmutableList;
import net.manametal.oapi.api.api.IM3Potion;
import net.manametal.oapi.api.api.anno.ImplInternal;
import net.minecraft.entity.player.EntityPlayer;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * @author Amaruq Illaujaq
 */
@ImplInternal
public interface IEffectHelper {
  /**
   * 为玩家添加一个效果。
   *
   * @param player    目标玩家，通常需要提交 EntityPlayerMP（逻辑服务端玩家）。
   * @param effect    IM3Effect 效果，可通过 {@link getEffectByName} 查询一个效果。
   * @param duration  效果持续时长，以 tick 为单位。
   * @param amplifier 效果生效等级，从 0 计数为 1 级。
   * @apiNote 与 {@link addEffect(EntityPlayer, IM3InstanceEffect)} 等价。
   * @see net.manametal.oapi.api.core.common.M3Effects
   */
  default void addEffect(@Nonnull final EntityPlayer player,
                         @Nonnull final IM3Potion effect,
                         final int duration,
                         final int amplifier) {
    final IM3InstanceEffect instanceEffect = this.ofInstanceEffect(effect, duration, amplifier);
    addEffect(player, instanceEffect);
  }

  /**
   * 为玩家添加一个效果。
   *
   * @param player 目标玩家，通常需要提交 EntityPlayerMP（逻辑服务端玩家）。
   * @param effect IM3InstanceEffect 效果，通过 {@link ofInstanceEffect} 或 {@link getEffects} 获取其实例器。
   */
  void addEffect(EntityPlayer player, IM3InstanceEffect effect);

  /**
   * 检查玩家是否持有效果。
   *
   * @param player 目标玩家，通常需要提交 EntityPlayerMP（逻辑服务端玩家）。
   * @param effect IM3Effect 效果，可通过 {@link getEffectByName} 查询一个效果。
   */
  boolean isEffectApply(EntityPlayer player, IM3Potion effect);

  default boolean isEffectApply(final EntityPlayer player, final IM3InstanceEffect effect) {
    return this.isEffectApply(player, effect.getEffect());
  }

  /**
   * 从玩家删除一个效果。如果玩家拥有效果且成功删除，返回 true。
   *
   * @param player 目标玩家，通常需要提交 EntityPlayerMP（逻辑服务端玩家）。
   * @param effect IM3Effect 效果，可通过 {@link getEffectByName} 查询一个效果。
   */
  boolean removeEffect(EntityPlayer player, IM3Potion effect);

  /**
   * 清空玩家全部效果。
   *
   * @param player 目标玩家，通常需要提交 EntityPlayerMP（逻辑服务端玩家）。
   */
  void removeAllEffect(EntityPlayer player);

  /**
   * 获取玩家全部效果。如果玩家没有效果，返回空列表。
   *
   * @param player 目标玩家，通常需要提交 EntityPlayerMP（逻辑服务端玩家）。
   */
  @Nonnull
  ImmutableList<IM3InstanceEffect> getEffects(EntityPlayer player);

  /**
   * 创建一个 InstanceEffect。
   *
   * @param effect    IM3Effect 效果，可通过 {@link getEffectByName} 查询一个效果。
   * @param duration  效果持续时长，以 tick 为单位。
   * @param amplifier 效果生效等级，从 0 计数为 1 级。
   */
  @Nonnull
  IM3InstanceEffect ofInstanceEffect(IM3Potion effect, int duration, int amplifier);

  /**
   * 从名称查询效果，这将包括其他模组已注册的效果。如果效果不存在，返回 null。
   *
   * @apiNote 此名称不是注册名，请使用效果原始名称，参见：{@link IM3Potion#getName()}
   */
  @Nullable
  IM3Potion getEffectByName(String name);
}
