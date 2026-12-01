package net.manametal.oapi.api.features;

import net.manametal.oapi.api.api.anno.ImplProxy;
import net.manametal.oapi.api.api.impl.IEffectHelper;

/**
 * @author Amaruq Illaujaq
 */
public final class M3DataBridge {
  @ImplProxy
  public static IEffectHelper EFFECT_HELPER = null;


  private M3DataBridge() {
  }
}
