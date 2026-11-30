package net.manametal.oapi.api.api.impl;

import com.google.common.collect.ImmutableList;
import net.manametal.oapi.api.api.IM3Effect;
import net.minecraft.entity.player.EntityPlayer;

/**
 * @author Amaruq Illaujaq
 */
public interface IEffectHelper {
  boolean addEffect(EntityPlayer player, IM3Effect effect, int duration, int amplifier);

  boolean removeEffect(EntityPlayer player, IM3Effect effect);

  ImmutableList<IM3InstanceEffect> getEffects(EntityPlayer player);

  void removeAllEffect(EntityPlayer player);

}
