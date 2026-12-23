// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.api.impl;

import net.manametal.oapi.api.api.IM3Potion;
import net.manametal.oapi.api.api.anno.ImplInternal;
import net.minecraft.entity.player.EntityPlayer;

import javax.annotation.Nonnull;

/**
 * @author Amaruq Illaujaq
 * @apiNote 为减少大量修改导致频繁扫描玩家数据，通过此接口修改的数据仅影响数据类。如需更新玩家持有的效果，请使用
 * {@link markDirty } 提交修改请求。请求会在下一个 tick 统一操作。
 */
@ImplInternal
public interface IM3InstanceEffect {
  /**
   * 效果类
   */
  @Nonnull
  IM3Potion getEffect();

  /**
   * 效果时长
   */
  int getDuration();

  void setDuration(int duration);

  /**
   * 效果等级
   */
  int getAmplifier();

  void setAmplifier(int amplifier);

  /**
   * 请求将修改后的数据传输到实现层，并更新玩家拥有的效果。
   */
  void markDirty(final EntityPlayer player);

  /**
   * 如果需要将效果附加给其他玩家，需要拷贝并创建一个新的持有栈。否则 {@link markDirty} 会影响相同对象。
   */
  @Nonnull
  IM3InstanceEffect copy();
}
