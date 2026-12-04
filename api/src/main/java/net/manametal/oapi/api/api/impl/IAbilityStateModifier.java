package net.manametal.oapi.api.api.impl;

import net.manametal.oapi.api.api.anno.ImplInternal;
import net.manametal.oapi.api.api.attributes.AbilityType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

import java.util.Collection;

/**
 * @author Amaruq Illaujaq
 */
@ImplInternal
public interface IAbilityStateModifier {
  /**
   * 提交一份属性修改清单。
   *
   * @param player 受影响玩家，不可为 {@link net.minecraftforge.common.util.FakePlayer FakePlayer}。
   * @param unique 唯一标记名称，如果状态机已存在此标记，则不会提交修改清单。
   * @param types  目标清单，不可为空，状态机会被提交其副本而非源对象。
   * @return 任意原因导致本次请求无法处理则返回 false。
   */
  boolean addModifierSupplier(EntityPlayer player, ResourceLocation unique, Collection<AbilityType> types);

// TODO change and remove, and temp modifier.
// TODO get modifier keys and temp keys.
}
