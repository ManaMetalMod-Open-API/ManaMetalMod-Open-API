// SPDX-License-Identifier: Non-AI MPL-2.0
/* This Source Code Form is subject to the terms of the (Non AI)
 * Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at
 * https://github.com/non-ai-licenses/non-ai-licenses/blob/main/NON-AI-MPL-2.0/.
 */
package net.manametal.oapi.api.api.anno;

import net.manametal.oapi.api.features.event.M3APISetupEvent;

import javax.annotation.CheckForNull;
import javax.annotation.meta.TypeQualifierNickname;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 带有该注解的注解标记的字段是公开 API 中的中间层的魔术变量，他们会在运行时由实现层供应其实现。
 * 带有此注解的字段的接口由 {@link net.manametal.oapi.api.api.impl} 提供。
 *
 * @see net.manametal.oapi.api.api.impl
 * @see M3APISetupEvent
 */
@Target(ElementType.FIELD)
@CheckForNull
@TypeQualifierNickname
@Retention(RetentionPolicy.SOURCE)
public @interface ImplProxy {
}
