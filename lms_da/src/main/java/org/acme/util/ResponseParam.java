package org.acme.util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;


/**
 * ResponseParam is a functional interface to create custom annotation.
 * Interface Names: ResponseParam.java
 * @version 1.0
 * @brief Functional interface to create custom annotation ResponseParam
 */

 
@Retention(RetentionPolicy.RUNTIME)
public @interface ResponseParam {
    public String name();
}
