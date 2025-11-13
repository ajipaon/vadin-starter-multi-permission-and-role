package com.example.ashpalt.security.annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE) // Untuk class/type
@Retention(RetentionPolicy.RUNTIME)
public @interface RequireRoleClass {
    String value() default "";
    String[] roles() default {};
    boolean requireAll() default false;
    String message() default "";
}