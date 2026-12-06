package net.manametal.oapi.api.api.anno;

import com.google.common.annotations.Beta;

import javax.annotation.Nullable;
import javax.annotation.meta.TypeQualifierNickname;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/**
 * 受此注解的数据结构未完成，并且将会自适应 {@link com.google.common.annotations.Beta @Beta}。
 */
@Beta
@Nullable
@TypeQualifierNickname
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.ANNOTATION_TYPE, ElementType.PACKAGE})
public @interface NotImplemented {
}
