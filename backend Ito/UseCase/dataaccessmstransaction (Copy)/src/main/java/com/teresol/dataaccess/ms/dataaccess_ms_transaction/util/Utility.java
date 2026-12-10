/*! \brief This folder has the utility class in which the utility functions for this microservice
are implemented.
 *
 *  Detailed description starts here.
 */
package com.teresol.dataaccess.ms.dataaccess_ms_transaction.util;


import java.lang.reflect.Field;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**  
* Following libraries and classes are imported in the class:
* 
* enterprise.context.RequestScoped:     Defines the scope of the class.
* java.lang.reflect.Field:              Field class is used to get the Declared Fields of class.
* sql.SQLException:                     It is used when method throws SQL Exception.             
* java.sql.ResultSet                    It is used to Execute the Queries.
* org.jboss.logging.Logger:             It is used to generate the logs for testing or debugging purpose.
* javax.inject.Inject:                  Inject is used to inject the Logger and Main Account Service classes to perform the functionality of these classes.
* java.util.List                        List of Dtos is returned so List is imported.
* sql.SQLException:                     It is used when method throws SQL Exception.
*/

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import org.jboss.logging.Logger;

/**
* Utility is the class where all the util methods are written. All logic that are not part of any business logic are written in Utility class.
* Class Names:      Utility.java
* Calling Classes:  Logger
* @version          1.0
* @brief            All logic that are not part of any business logic are written in Utility class.
*/

@ApplicationScoped
public class Utility {
    @Inject
    Logger logger;

    @Inject
    ConstantValues constantValues;


    private Utility() { } //Prevent the class from being constructed
    
    public static boolean checkEquality(List<String> list1, List<String> list2){
        return (list1.size()==list2.size());

    }
    public static boolean isStringNotNullNorEmpty(String string)
    {
        if(string!=null && string.trim().length()>0 && !string.replace("-", "").replace("/","").replace(" ", "").trim().equals(""))
            return string.trim().length()>0;
        return false;
    }

    /**
    * Check where the class is passed is Primitive type or not.
    * @param type
    * @return boolean
    */
    public static boolean isPrimitive(Class<?> type) {
        return (type == int.class || type == long.class || type == double.class || type == float.class
        || type == boolean.class || type == byte.class || type == char.class || type == short.class);
    }
    
    /**
    * If the class is primitive then it is converted.
    * @param type
    * @return type
    */
    public static Class<?> boxPrimitiveClass(Class<?> type) {
        if (type == int.class) {
            return Integer.class;
        } else if (type == long.class) {
            return Long.class;
        } else if (type == double.class) {
            return Double.class;
        } else if (type == float.class) {
            return Float.class;
        } else if (type == boolean.class) {
            return Boolean.class;
        } else if (type == byte.class) {
            return Byte.class;
        } else if (type == char.class) {
            return Character.class;
        } else if (type == short.class) {
            return Short.class;
        } else {
            String string = "class '" + type.getName() + "' is not a primitive";
            throw new IllegalArgumentException(string);
        }
    }

    public Object loadResultSetIntoObject(ResultSet rst, Object object)
            throws IllegalArgumentException, IllegalAccessException, SQLException {
        try {
            Class<?> zclass = object.getClass();
            for (Field field : zclass.getDeclaredFields()) {
                try{
                    field.setAccessible(true);
                    Table column = field.getAnnotation(Table.class);
                    ResponseParam responseParam = field.getAnnotation(ResponseParam.class);


                    Object value = rst.getObject(column.column());
                    Class<?> type = field.getType();
                    if (isPrimitive(type)) {
                        Class<?> boxed = boxPrimitiveClass(type);
                        value = boxed.cast(value);
                        System.out.println("object:::"+object+"value:::"+value);
                    }

                    field.set(object, value);
                }catch(Exception e){
                    // System.out.println("exception:::"+e);
                    continue;
                }

            }

            return object;
        } catch (Exception e) {
            //
        }

        return new Object();
    }

    public String nullToEmptyStr(String str){
        if(str == null){
            return "";
        }
        return str;
    }

    public String ExceptionErrors(String getMessage)
    {

        if(getMessage.contains("UNIQUE KEY")){
            return constantValues.projectName + constantValues.uniqueKeyConstraintCode + " : "+ constantValues.uniqueKeyConstraintDesc;
        }
        else if(getMessage.contains("timeout")){
            return constantValues.projectName + constantValues.timeOutCode + " : "+ constantValues.timeOutDesc;
        }
        else if(getMessage.contains("FOREIGN KEY"))
        {
            logger.info("Foreign Key Exception");
            return constantValues.projectName + constantValues.foreignKeyConstraintCode + " : "+ constantValues.foreignKeyConstraintDesc;
        }
        else if(getMessage.contains("NullPointerException"))
        {
            logger.info("Null Pointer Exception Exception");
            return constantValues.projectName + constantValues.nullPointerExceptionCode + " : "+ constantValues.nullPointerExceptionDesc;
        }
        else if(getMessage.contains("SQLCODE=-420, SQLSTATE=22018, SQLERRMC=DECFLOAT"))
        {
            logger.info("Invalid Date Format");
            return constantValues.projectName + constantValues.invalidDateFormatCode + " : "+ constantValues.invalidDateFormatDesc;
        }
        else if(getMessage.contains("SQLCODE=-803, SQLSTATE=23505, SQLERRMC=2"))
        {
            logger.info("Sql Integrity Constraint Violation Exception");
            return constantValues.projectName + constantValues.integrityConstraindeCode + " : "+ constantValues.integrityConstraindeCodeDesc;
        }
        else if(getMessage.contains("SQLCODE=-180, SQLSTATE=22007, SQLERRMC=null"))
        {
            logger.info("Invalid Date Format");
            return constantValues.projectName + constantValues.invalidDateOrTimeFormatCode + " : "+ constantValues.invalidDateOrTimeFormatDesc;
        }
        else if(getMessage.contains("SQLCODE=-420, SQLSTATE=22018, SQLERRMC=DECIMAL"))
        {
            logger.info("Invalid Decimal/Integer Format");
            return constantValues.projectName + constantValues.invalidDecimalFormatCode + " : "+ constantValues.invalidDecimalFormatDesc;
        }
        else if(getMessage.contains("SQLCODE=-206, SQLSTATE=42703"))
        {
            logger.info("Invalid format for String datatype");
            return constantValues.projectName + constantValues.invalidStringDataTypeCode + " : "+ constantValues.invalidStringDataTypeDesc;
        }
        else if(getMessage.contains("SQLCODE=-180, SQLSTATE=22007, SQLERRMC=null"))
        {
            logger.info("Invalid Date Time Format");
            return constantValues.projectName + constantValues.invalidDateTimeFormatCode + " : "+ constantValues.invalidDateTimeFormatDesc;
        }
        else if(getMessage.contains("SQLCODE=-204, SQLSTATE=42704"))
        {
            logger.info("Table Does not Exists");
            return constantValues.projectName + constantValues.invalidTableNameCode + " : "+ constantValues.invalidTableNameDesc;
        }
        else if(getMessage.contains("SQLCODE=-104, SQLSTATE=42601"))
        {
            logger.info("Object Name was correctly specified in the SQL");
            return constantValues.projectName + constantValues.invalidObjectNameCode + " : "+ constantValues.invalidObjectNameDesc;
        }
        else if(getMessage.contains("Invalid object name"))
        {
            logger.info("Field Does not Exists");
            return constantValues.projectName + constantValues.invalidFieldCode + " : "+ constantValues.invalidFieldDesc;
        }
        else if(getMessage.contains("Invalid column name"))
        {
            logger.info("Column Does not Exists");
            return constantValues.projectName + constantValues.invalidColumnCode + " : "+ constantValues.invalidColumnDesc;
        }
        else if(getMessage.contains("SQLCODE=-433, SQLSTATE=22001"))
        {
            logger.info("Value null is too long.");
            return constantValues.projectName + constantValues.tooLongValueCode + " : "+ constantValues.tooLongValueDesc;
        }
        else{
            logger.info("General Exception");
            return constantValues.projectName + constantValues.generalExceptionCode + " : "+ constantValues.generalExceptionDesc;
        }
    }

    public String replaceString(String str){
        if(str == null){
            return "";
        }
        else {
            str = str.replace("'","''");
            return str;
        }
    }
}