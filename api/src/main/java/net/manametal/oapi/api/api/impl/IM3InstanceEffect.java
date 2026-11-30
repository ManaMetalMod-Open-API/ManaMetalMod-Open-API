package net.manametal.oapi.api.api.impl;

import net.manametal.oapi.api.api.IM3Effect;

/**
 * @author Amaruq Illaujaq
 * @apiNote 为减少大量修改导致频繁扫描玩家数据，通过此接口修改的数据仅影响数据类。如需更新玩家持有的效果，请使用
 * {@link markDirty } 提交修改请求。请求会在下一个 tick 统一操作。
 */
public interface IM3InstanceEffect {
  /**
   * 效果类
   */
  IM3Effect getEffect();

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
  void markDirty();
}
