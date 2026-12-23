// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.api;

import com.google.common.collect.ImmutableMap;
import net.manametal.oapi.api.features.event.M3APISetupEvent;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Collection;

/**
 * @param <ID> 被注册数据的标记，通常为 {@link net.minecraft.util.ResourceLocation}
 *             作为注册名使用。
 * @param <T>  被注册数据。
 * @author Amaruq Illaujaq
 */
public interface IRegister<ID, T> {
  /**
   * 获取主要不可变注册表。此注册表为注册器持有表的副本且不可改变。
   *
   * @apiNote 此方法供检查与批注册使用。任何时候都应该优先考虑使用方法 {@link find} 与 {@link get}。
   */
  ImmutableMap<ID, T> getRegistry();

  /**
   * 获取全部被注册对象，
   */
  Collection<T> getValues();

  /**
   * 注册数据。数据的注册通常发生在 {@link M3APISetupEvent.Start}。
   * 期间可以持续注册或取消注册数据。
   *
   * @see unregister
   */
  T register(@Nonnull final ID id, @Nullable final T obj);

  /**
   * 取消注册数据。通常而言不应该主动取消注册数据。这个方法预留给任何与其他同样使用了 M3OAPI 的模组进行兼容性调整或取代。
   */
  T unregister(@Nonnull final ID id);

  /**
   * 从注册名查询数据。
   */
  @Nullable
  T get(@Nonnull final ID name);

  /**
   * 通过被注册数据反查注册名。
   */
  @Nullable
  ID find(@Nonnull final T obj);
}
