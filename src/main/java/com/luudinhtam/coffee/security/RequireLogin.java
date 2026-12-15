package com.luudinhtam.coffee.security;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE}) // regulate WHERE @RequireLogin can be placed
// ElementType.METHOD - On a method, a process function in a controller
// ElementType.TYPE - On a class, means all methods in that class will be affected
// If I place @RequireLogin on field or parameter, compiler will show error

@Retention(RetentionPolicy.RUNTIME) // regulate HOW LONG the annotation will exist
// RUNTIME: exist while the program is running

public @interface RequireLogin {
    // Why @interface, not interface ?
    // @interface is a special syntax in Java, used for declare an annotation
    // @interface will tell complier this class is an ANNOTATION

    Role role() default Role.ANY;

    String message() default "You are not allowed to access this page!";

}
