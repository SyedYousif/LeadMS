/*! \brief This folder holds all custom exceptions that this service will use.
 *        
 *
 *  Detailed description starts here.
 */
package com.teresol.dataaccess.ms.dataaccess_ms_transaction.exceptions;


/**
 * ListNotEqualException is the class where all the exception are created.
 * Class Names:         ListNotEqualException .java
 * @version             1.0
 * @brief               Contains all Custom Exceptions of Transaction Details service.
 */

public class ListNotEqualExceptions extends Exception {
    public ListNotEqualExceptions(String errorMessage) {
    super(errorMessage);  
    }  
}  
