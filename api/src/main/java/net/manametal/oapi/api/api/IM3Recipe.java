// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.api;

import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;

import java.util.Collection;

/**
 * @author Amaruq Illaujaq
 */
public interface IM3Recipe {
  /**
   * 合成输入物品。输入长度取决于食谱需求。
   */
  ImmutableList<Collection<ItemStack>> getInputs();

  /**
   * 合成输出物品。输入长度取决于食谱需求，通常只需要输入一件物品。
   */
  ImmutableList<ItemStack> getOutputs();
}
