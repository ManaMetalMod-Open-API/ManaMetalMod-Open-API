package net.manametal.oapi.api.api.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;


/**
 * 受此注解标记的类，字段或方法不应由外部调用或实现。此注解用于标记目标属于 OAPI 实现层策略或内部策略。<br />
 * 此注解不具备传递性，它仅标记受标记对象而不干涉其子类中的实现。如果子类任需保留，请重新标记。
 */
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.ANNOTATION_TYPE, ElementType.PACKAGE})
public @interface ImplInternal {
}
