package com.teresol.core.api.core_api_tieup.util;

import javax.enterprise.context.ApplicationScoped;

/**
 * 
 * Class Names: Utility.java
 * Calling Classes:
 * 
 * @author mushahid
 * @version 1.0
 * @return All the utilities.
 * @brief All logic that are not part of any business logic are written in Utility class
 */

@ApplicationScoped
public class Utility {
    private Utility(){
        
    }

    public String nullToEmptyStr(String str){
        if(str == null){
            return "";
        }
        return str;
    }
}
