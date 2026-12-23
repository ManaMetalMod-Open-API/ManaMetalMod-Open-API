// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.features.event;

import cpw.mods.fml.common.eventhandler.Cancelable;
import cpw.mods.fml.common.eventhandler.Event;
import net.manametal.oapi.api.api.anno.NotImplemented;
import net.manametal.oapi.api.api.impl.IM3InstanceEffect;
import net.minecraft.entity.player.EntityPlayer;

/**
 * @author Amaruq Illaujaq
 */
@NotImplemented
public class M3EffectEvent extends Event {
  private final EntityPlayer target;
  private final IM3InstanceEffect effect;

  private M3EffectEvent(final EntityPlayer player, final IM3InstanceEffect effect) {
    this.target = player;
    this.effect = effect;
  }

  public EntityPlayer getTarget() {
    return target;
  }

  public IM3InstanceEffect getEffect() {
    return effect;
  }

  /**
   * 当玩家获得新 Effect 时广播，此事件将会返回 IM3InstanceEffect。<br />
   * 如果事件被取消，则玩家不会被附加此效果。
   */
  @Cancelable
  public static final class Add extends M3EffectEvent {
    private Add(final EntityPlayer player, final IM3InstanceEffect effect) {
      super(player, effect);
    }
  }

  /**
   * 当玩家删除 Effect 时广播，此事件没有返回值。
   * 如果事件被取消，则玩家不会被删除此效果。
   */
  @Cancelable
  public static final class Remove extends M3EffectEvent {
    private Remove(final EntityPlayer player, final IM3InstanceEffect effect) {
      super(player, effect);
    }
  }

  /**
   * 玩家携带的 Effect 结束时广播。此事件没有返回值，不可取消。
   */
  public static final class End extends M3EffectEvent {
    private End(final EntityPlayer player, final IM3InstanceEffect effect) {
      super(player, effect);
    }
  }

  /**
   * 玩家携带的 Effect 每个 tick 广播。此事件没有返回值，不可取消。
   */
  public static final class Tick extends M3EffectEvent {
    private Tick(final EntityPlayer player, final IM3InstanceEffect effect) {
      super(player, effect);
    }
  }
}
