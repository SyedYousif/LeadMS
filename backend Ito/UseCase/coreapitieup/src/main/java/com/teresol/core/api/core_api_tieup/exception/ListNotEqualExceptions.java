/*! \brief This folder holds all custom exceptions that this service will use.
 *        
 *
 *  Detailed description starts here.
 */
package com.teresol.core.api.core_api_tieup.exception;


/**
 * ListNotEqualException is the class where all the exception are created.
 * Class Names:         ListNotEqualException .java
 * @version             1.0
 * @brief               Contains all Custom Exceptions of TieUpValidate service.
 */

public class ListNotEqualExceptions extends Exception {
    public ListNotEqualExceptions(String errorMessage) {
    super(errorMessage);  
    }  
}  
