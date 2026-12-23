package net.manametal.oapi.api.common;

import net.manametal.oapi.api.api.attributes.AbilityType;

import java.util.Objects;

/**
 * @author Amaruq Illaujaq
 */
public final class M3Ability {
  public final AbilityType type;
  public final float value;

  public M3Ability(final AbilityType type, final float value) {
    this.type = type;
    this.value = value;
  }

  @Override
  public boolean equals(final Object o) {
    if (Objects.isNull(o) || getClass() != o.getClass()) {
      return false;
    }
    final M3Ability ability = (M3Ability) o;
    return Float.compare(value, ability.value) == 0 && type == ability.type;
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, value);
  }
}
