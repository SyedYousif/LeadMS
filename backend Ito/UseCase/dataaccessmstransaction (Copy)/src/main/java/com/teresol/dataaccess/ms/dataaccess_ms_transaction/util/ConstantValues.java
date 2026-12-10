package com.teresol.dataaccess.ms.dataaccess_ms_transaction.util;

import javax.enterprise.context.RequestScoped;

@RequestScoped
public class ConstantValues {

    public static  String projectName = "TIEUP ";

    public static String successMessageCode = "200";
    public static String successfullyInsertedMessageDesc = "Data Inserted Successfully!";
    public static String successfullyUpdatedMessageDesc = "Data Updated Successfully!";

    public static String dataNotFoundCode = "201";
    public static String dataNotFoundDesc = "No Data Found Against ";

    public static String dataNotUpdatedCode = "202";
    public static String dataNotUpdatedDesc = "No Data Updated Against ";

    public static String dataNotInsertedCode = "203";
    public static String dataNotInsertedDesc = "No Data Inserted Against the Request";

    public static String invalidParametersCode = "204";
    public static String invalidParametersDesc = "Invalid Parameters! Please Try Again with Valid Parameters";

    public static String uniqueKeyConstraintCode = "205";
    public static String uniqueKeyConstraintDesc = "Duplicate unique key exception";
    public static String timeOutCode = "206";
    public static String timeOutDesc = "Connection Timeout while connecting with database";
    public static String foreignKeyConstraintCode = "207";
    public static String foreignKeyConstraintDesc = "The INSERT statement conflicted with the FOREIGN KEY constraint";
    public static String nullPointerExceptionCode = "208";
    public static String nullPointerExceptionDesc = "Null Pointer Exception";
    public static String invalidDateFormatCode = "209";
    public static String invalidDateFormatDesc = "Invalid Date Format";
    public static String invalidDateOrTimeFormatCode = "210";
    public static String invalidDateOrTimeFormatDesc = "The length or string representation of a DATE, TIME, or TIMESTAMP value does not conform to any valid format";
    public static String invalidDecimalFormatCode = "211";
    public static String invalidDecimalFormatDesc = "A character string passed to the DECIMAL function did not conform to the rules for forming an SQL integer or decimal constant";
    public static String invalidStringDataTypeCode = "212";
    public static String invalidStringDataTypeDesc = "Invalid format for String Datatype";
    public static String invalidDateTimeFormatCode = "213";
    public static String invalidDateTimeFormatDesc = "Invalid DateTime Format";
    public static String invalidTableNameCode = "214";
    public static String invalidTableNameDesc = "The Requested table does not exist! / Invalid Table Name";

    public static String invalidFieldCode = "215";
    public static String invalidFieldDesc = "Requested Object Does Not Exists / Invalid Object Name!";

    public static String invalidColumnCode = "216";
    public static String invalidColumnDesc = "Invalid Parameters! Please Try Again with Valid Parameters";

    public static String integrityConstraindeCode = "217";
    public static String integrityConstraindeCodeDesc = "Duplicate value insertion for the index key / Unique constraint or unique index identified";

    public static String invalidObjectNameCode = "218";
    public static String invalidObjectNameDesc = "Verify That The Object Name Was Correctly Specified In The SQL Statement";

    public static String tooLongValueCode = "219";
    public static String tooLongValueDesc = "Value is too long for the given column";


    public static String generalExceptionCode = "220";
    public static String generalExceptionDesc = "General Exception Occur";

}
