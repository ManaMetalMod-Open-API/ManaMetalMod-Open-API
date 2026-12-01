package net.manametal.oapi.api.api.anno;

import net.manametal.oapi.api.core.M3ApiRegisterEvent;

import javax.annotation.Nonnull;
import javax.annotation.meta.TypeQualifierNickname;
import javax.annotation.meta.When;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/**
 * 带有该注解的注解标记的字段是公开 API 中的中间层的魔术变量，他们会在运行时由实现层供应其实现。
 * 带有此注解的字段的接口由 {@link net.manametal.oapi.api.api.impl} 提供。
 *
 * @see net.manametal.oapi.api.api.impl
 * @see M3ApiRegisterEvent
 */
@Target(ElementType.FIELD)
@Nonnull(when = When.MAYBE)
@TypeQualifierNickname
public @interface ImplProxy {
}
