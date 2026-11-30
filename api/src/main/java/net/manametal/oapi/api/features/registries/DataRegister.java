// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.features.registries;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableSet;
import net.manametal.oapi.api.api.IRegister;
import net.manametal.oapi.api.info.ModLogger;
import net.minecraft.util.ResourceLocation;

import javax.annotation.CheckForNull;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Objects;

/**
 * @author Amaruq Illaujaq
 * @see IRegister
 */
public class DataRegister<T> extends DeferredRegister<T> {
  protected DataRegister(@Nullable String name) {
    super(name);
  }

  public static <T> DataRegister<T> create() {
    return new DataRegister<>(null);
  }

  public static <T> DataRegister<T> create(@Nullable String name) {
    return new DataRegister<>(name);
  }
}
