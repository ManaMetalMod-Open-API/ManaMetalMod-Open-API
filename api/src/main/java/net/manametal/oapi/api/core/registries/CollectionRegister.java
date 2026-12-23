// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.core.registries;

import com.google.common.annotations.Beta;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import net.manametal.oapi.api.api.IRegister;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;

/**
 * 无映射注册表。
 *
 * @author Amaruq Illaujaq
 */
@Beta
public class CollectionRegister<T> implements IRegister<T, T> {
  private final ArrayList<T> objectRegistry = Lists.newArrayList();

  private CollectionRegister() {
  }

  public static <T> CollectionRegister<T> create() {
    return new CollectionRegister<>();
  }

  @Override
  public ImmutableMap<T, T> getRegistry() throws UnsupportedOperationException {
    final ImmutableMap.Builder<T, T> builder = ImmutableMap.builder();
    this.objectRegistry.forEach(it -> builder.put(it, it));
    return builder.build();
  }

  @Override
  public Collection<T> getValues() {
    return ImmutableList.copyOf(this.objectRegistry);
  }

  public T register(@Nonnull final T t) {
    return this.register(t, null);
  }

  @Override
  public T register(@Nonnull final T t, @Nullable final T unused) {
    this.objectRegistry.add(t);
    return t;
  }

  @Override
  public T unregister(@Nonnull final T t) {
    return this.objectRegistry.remove(t) ? t : null;
  }

  @Nullable
  @Override
  public T get(@Nonnull final T name) {
    return name;
  }

  @Nullable
  @Override
  public T find(@Nonnull final T obj) {
    return obj;
  }
}
