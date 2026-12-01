package net.manametal.oapi.api.features;

import net.manametal.oapi.api.api.IM3Potion;
import net.manametal.oapi.api.core.registries.Registries;
import net.minecraft.util.ResourceLocation;

import java.util.Objects;

/**
 * @author Amaruq Illaujaq
 */
public final class M3Register {
  private M3Register() {
  }

  public static IM3Potion registerPotion(final IM3Potion potion) {
    Objects.requireNonNull(potion);
    assert Objects.nonNull(potion.getIcon());

    final ResourceLocation registerName =
      new ResourceLocation(potion.getIcon().getResourceDomain(), potion.getName());
    return Registries.POTION_EFFECTS.register(registerName, potion);
  }
}
