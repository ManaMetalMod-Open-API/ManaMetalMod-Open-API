// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.common;

import net.manametal.oapi.api.api.IM3Potion;
import net.manametal.oapi.api.features.M3Register;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Objects;

/**
 * @author Amaruq Illaujaq
 */
public class M3Potion implements IM3Potion {
  protected final String name;
  protected final ResourceLocation resourceLocation;

  public M3Potion(final String name, final String icon) {
    this.name = name;
    this.resourceLocation = icon.contains(":")
      ? new ResourceLocation(icon)
      : new ResourceLocation(M3Register.getModID(), icon);
  }

  @Nonnull
  @Override
  public String getName() {
    return this.name;
  }

  @Nullable
  @Override
  public ResourceLocation getIcon() {
    return this.resourceLocation;
  }

  @Override
  public boolean equals(final Object o) {
    if (!(o instanceof M3Potion)) {
      return false;
    }

    final M3Potion potion = (M3Potion) o;
    return Objects.equals(getName(), potion.getName()) && Objects.equals(resourceLocation, potion.resourceLocation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getName(), resourceLocation);
  }
}
