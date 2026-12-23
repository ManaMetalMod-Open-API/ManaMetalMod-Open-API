// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.features.event;

import cpw.mods.fml.common.eventhandler.Event;
import net.manametal.oapi.api.api.anno.ImplInternal;
import net.manametal.oapi.api.core.registries.Registries;

/**
 * M3 API 启动时事件，由 FMLCommonHandler 广播。
 *
 * @author Amaruq Illaujaq
 */
@ImplInternal
public class M3APISetupEvent extends Event {
  private M3APISetupEvent() {}

  /**
   * 此事件期间将允许开发者注册数据到 M3，窗口期间，全部带有
   * {@link net.manametal.oapi.api.api.anno.ImplProxy @ImplProxy } 注解的字段
   * 将会由实现层提供实例对象。
   * <p/>
   * 这个事件没有结果。
   */
  public static final class Start extends M3APISetupEvent {
  }

  /**
   * 此事件仅用于通知注册窗口即将关闭 ，任何需要与其他采用 M3OAPI 的模组进行兼容性调整的内容可放置于此事件
   * 下。此事件发生时还未将数据推送至 M3 API。<br />
   * 此事件生命周期结束后，全部临时注册器将会被销毁。
   * <p/>
   * 这个事件没有结果。
   *
   * @see Registries.Temp
   */
  public static final class Stop extends M3APISetupEvent {
  }
}
