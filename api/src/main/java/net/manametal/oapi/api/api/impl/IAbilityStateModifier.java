// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.api.impl;

import com.google.common.annotations.Beta;
import net.manametal.oapi.api.api.anno.ImplInternal;
import net.manametal.oapi.api.api.anno.NotImplemented;
import net.manametal.oapi.api.api.attributes.AbilityType;
import net.manametal.oapi.api.common.M3Ability;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

import java.util.Collection;

/**
 * 属性修改器提交的修改是临时的，它会在玩家退出游戏的时候被清空。如需持久持有，请使用 <未完成>。参见：<未完成>。
 *
 * @author Amaruq Illaujaq
 */
@ImplInternal
public interface IAbilityStateModifier {
  /**
   * 提交并立刻生效能力修改器。当存在已生效的修改器时，不会由新的覆盖旧的。
   *
   * @param player 受影响玩家，不可为 {@link net.minecraftforge.common.util.FakePlayer FakePlayer}。
   * @param unique 唯一标记名称。
   * @param types  目标清单，不可为空，状态机会被提交其副本而非源对象。
   * @return 任意原因导致本次请求无法处理则返回 false。
   * @apiNote 此 API 方法通常是安全的，可实时调用的。如果需要强替换，请改用 {@link applyModifierForce}
   */
  boolean applyModifier(EntityPlayer player, ResourceLocation unique, Collection<M3Ability> types);

  /**
   * 移除指定的已生效能力修改器。
   *
   * @param player 受影响玩家，不可为 {@link net.minecraftforge.common.util.FakePlayer FakePlayer}。
   * @param unique 唯一标记名称。
   * @return 效果不存在则返回 false。
   */
  boolean removeModifier(EntityPlayer player, ResourceLocation unique);

  /**
   * 检查目标玩家是否持有目标修改器。
   *
   * @param player 受影响玩家，不可为 {@link net.minecraftforge.common.util.FakePlayer FakePlayer}。
   * @param unique 唯一标记名称。
   */
  boolean isModifierApply(EntityPlayer player, ResourceLocation unique);

  /**
   * 强行生效修改器，此方法会在常规推送失败时删除原始修改器并替换新的。
   *
   * @param player 受影响玩家，不可为 {@link net.minecraftforge.common.util.FakePlayer FakePlayer}。
   * @param unique 唯一标记名称。
   * @param types  目标清单，不可为空，状态机会被提交其副本而非源对象。
   */
  default void applyModifierForce(final EntityPlayer player, final ResourceLocation unique,
                                  final Collection<M3Ability> types) {
    if (this.isModifierApply(player, unique)) {
      this.removeModifier(player, unique);
    }
    this.applyModifier(player, unique, types);
  }


  /** BETA MOTHED **/

  // XXX: 此处应该不使用 Cache，而是使用注册表。
  // NOTE: 此处的 Cache（Queue） 应该具有持续持有而不会被淘汰的特征。

  /**
   * 保存修改器到缓存队列，适用于短期内频繁调取的修改器。如果缓存中已经存在一个修改器，则会覆盖它。<br />
   * 这不会影响已生效的修改器。<p />
   *
   * @param unique 唯一标记名称。
   * @param types  目标清单，不可为空，状态机会被提交其副本而非源对象。
   * @beta 请不要使用此方法于正式生产环境！
   */
  @Beta
  @NotImplemented
  Collection<AbilityType> addModifierCache(ResourceLocation unique, Collection<AbilityType> types);

  /**
   * @param unique
   * @return
   */
  @Beta
  @NotImplemented
  boolean applyModifierCache(ResourceLocation unique);
}
