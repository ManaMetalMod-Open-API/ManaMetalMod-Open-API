// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.core.events;

import cpw.mods.fml.common.eventhandler.Event;
import net.manametal.oapi.api.features.registries.Registries;

/**
 * @author Amaruq Illaujaq
 */
public class M3ApiRegisterEvent extends Event {
  public static class Start {
  }

  /**
   * 当全部数据注册完毕后推送。此事件意味着可以调用 M3 相关数据。
   * <p>
   * 此事件意味着 API 生命周期已经结束，并且数据会被销毁。
   */
  public static class Stop {
  }
}
