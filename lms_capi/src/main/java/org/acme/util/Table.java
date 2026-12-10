package org.acme.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Table is a functional interface to create custom annotation.
 * Interface Names: Table.java
 * @version 1.0
 * @brief Functional interface to create custom annotation Table
*/

@Retention(RetentionPolicy.RUNTIME)
public @interface Table {
    public String name() default "";
    public String column() default "";
}