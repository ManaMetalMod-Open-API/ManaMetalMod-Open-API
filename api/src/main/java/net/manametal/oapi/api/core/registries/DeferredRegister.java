// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.core.registries;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableSet;
import net.manametal.oapi.api.api.IRegister;
import net.manametal.oapi.api.core.info.APILogger;
import net.minecraft.util.ResourceLocation;

import javax.annotation.CheckForNull;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Objects;

/**
 * 常规注册表。
 *
 * @author Amaruq Illaujaq
 * @see IRegister
 */
public class DeferredRegister<T> implements IRegister<ResourceLocation, T> {
  protected final BiMap<ResourceLocation, T> objectRegistry = HashBiMap.create();
  protected final String registerName;

  protected DeferredRegister(@Nullable final String name) {
    this.registerName = Objects.nonNull(name) ? name : "non-named register";
  }

  public static <T> DeferredRegister<T> create() {
    return new DeferredRegister<>(null);
  }

  public static <T> DeferredRegister<T> create(@Nullable final String name) {
    return new DeferredRegister<>(name);
  }

  @Override
  public ImmutableBiMap<ResourceLocation, T> getRegistry() {
    return ImmutableBiMap.copyOf(this.objectRegistry);
  }

  @Override
  public Collection<T> getValues() {
    return ImmutableSet.copyOf(this.objectRegistry.values());
  }

  @Nonnull
  @Override
  public T register(@Nonnull final ResourceLocation resourceLocation, final T obj) {
    Objects.requireNonNull(resourceLocation);
    Objects.requireNonNull(obj);

    this.objectRegistry.put(resourceLocation, obj);
    return obj;
  }

  @CheckForNull
  @Override
  public T unregister(@Nonnull final ResourceLocation resourceLocation) {
    Objects.requireNonNull(resourceLocation);

    if (!this.objectRegistry.containsKey(resourceLocation)) {
      APILogger.LOGGER.error(
        "Can't find the target will unregister: {}",
        resourceLocation.toString()
      );

      return null;
    }

    return this.objectRegistry.remove(resourceLocation);
  }

  @Nullable
  @Override
  public ResourceLocation find(@Nonnull final T obj) {
    return null;
  }

  @Nullable
  @Override
  public T get(@Nonnull final ResourceLocation name) {
    return this.objectRegistry.get(name);
  }
}
