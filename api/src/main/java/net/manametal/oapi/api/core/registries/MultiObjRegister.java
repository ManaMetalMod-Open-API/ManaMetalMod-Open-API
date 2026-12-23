// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.core.registries;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Multimap;
import net.manametal.oapi.api.api.IRegister;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/**
 * 多映射目标注册表，用于注册需集中管理类型数据。
 *
 * @author Amaruq Illaujaq
 * @see net.manametal.oapi.api.api.IRegister
 */
public class MultiObjRegister<R, T> implements IRegister<R, Collection<T>> {
  private final Multimap<R, T> objectTable = HashMultimap.create();

  private MultiObjRegister() {
  }

  public static <R, T> MultiObjRegister<R, T> create() {
    return new MultiObjRegister<>();
  }

  @Override
  public ImmutableMap<R, Collection<T>> getRegistry() {
    return ImmutableMap.copyOf(this.objectTable.asMap());
  }

  @Override
  public Collection<Collection<T>> getValues() {
    return Collections.singleton(ImmutableList.copyOf(this.objectTable.values()));
  }

  @SafeVarargs
  public final void register(@Nonnull final R r, final T... obj) {
    Objects.requireNonNull(r);
    Objects.requireNonNull(obj);

    this.objectTable.putAll(r, ImmutableList.copyOf(obj));
  }

  @Override
  public Collection<T> register(@Nonnull final R r, final Collection<T> obj) {
    Objects.requireNonNull(r);
    Objects.requireNonNull(obj);

    this.objectTable.putAll(r, obj);
    return obj;
  }

  @Override
  public Collection<T> unregister(@Nonnull final R r) {
    return this.objectTable.removeAll(r);
  }

  @Nullable
  @Override
  public Collection<T> get(@Nonnull final R name) {
    Objects.requireNonNull(name);
    return this.objectTable.get(name);
  }

  @Nullable
  @Override
  public R find(@Nonnull final Collection<T> obj) {
    final Set<R> keys = this.objectTable.keySet();
    return keys
      .stream()
      .filter(it -> this.objectTable.get(it).containsAll(obj))
      .findFirst().orElse(null);
  }
}
