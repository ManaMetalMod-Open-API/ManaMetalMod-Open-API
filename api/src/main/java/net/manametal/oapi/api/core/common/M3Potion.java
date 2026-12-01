package net.manametal.oapi.api.core.common;

import cpw.mods.fml.common.Loader;
import net.manametal.oapi.api.api.IM3Potion;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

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
      : new ResourceLocation(Loader.instance().activeModContainer().getModId(), icon);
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
}
