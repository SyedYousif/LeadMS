package com.teresol.dataaccess.ms.dataaccess_ms_transaction.connection;
import java.util.Vector;



public class PasswordDecrypter {
    
    private PasswordDecrypter() {
    }

    public static String getDecryptPsw(String localUserID, String localPassword) {
        StringBuilder localDecryptPassword = new StringBuilder();
        int localCodeSetIndex = -1;
        //vector for storing the Code Set	
        Vector <String> localCodeSet = new Vector<>(2, 2);
        localCodeSet.addElement("0");
        localCodeSet.addElement("*");
        localCodeSet.addElement("1");
        localCodeSet.addElement("N");
        localCodeSet.addElement("2");
        localCodeSet.addElement("G");
        localCodeSet.addElement("3");
        localCodeSet.addElement("Z");
        localCodeSet.addElement("4");
        localCodeSet.addElement("=");
        localCodeSet.addElement("5");
        localCodeSet.addElement("R");
        localCodeSet.addElement("6");
        localCodeSet.addElement("A");
        localCodeSet.addElement("7");
        localCodeSet.addElement("P");
        localCodeSet.addElement("8");
        localCodeSet.addElement("3");
        localCodeSet.addElement("9");
        localCodeSet.addElement("?");
        localCodeSet.addElement("10");
        localCodeSet.addElement("K");
        localCodeSet.addElement("11");
        localCodeSet.addElement("2");
        localCodeSet.addElement("12");
        localCodeSet.addElement("Q");
        localCodeSet.addElement("13");
        localCodeSet.addElement("/");
        localCodeSet.addElement("14");
        localCodeSet.addElement("V");
        localCodeSet.addElement("15");
        localCodeSet.addElement("6");
        localCodeSet.addElement("16");
        localCodeSet.addElement("D");
        localCodeSet.addElement("17");
        localCodeSet.addElement("F");
        localCodeSet.addElement("18");
        localCodeSet.addElement("O");
        localCodeSet.addElement("19");
        localCodeSet.addElement("C");
        localCodeSet.addElement("20");
        localCodeSet.addElement("X");
        localCodeSet.addElement("21");
        localCodeSet.addElement("9");
        localCodeSet.addElement("22");
        localCodeSet.addElement("M");
        localCodeSet.addElement("23");
        localCodeSet.addElement(";");
        localCodeSet.addElement("24");
        localCodeSet.addElement("U");
        localCodeSet.addElement("25");
        localCodeSet.addElement("8");
        localCodeSet.addElement("26");
        localCodeSet.addElement("J");
        localCodeSet.addElement("27");
        localCodeSet.addElement("E");
        localCodeSet.addElement("28");
        localCodeSet.addElement("I");
        localCodeSet.addElement("29");
        localCodeSet.addElement("4");
        localCodeSet.addElement("30");
        localCodeSet.addElement("T");
        localCodeSet.addElement("31");
        localCodeSet.addElement(":");
        localCodeSet.addElement("32");
        localCodeSet.addElement("1");
        localCodeSet.addElement("33");
        localCodeSet.addElement("Y");
        localCodeSet.addElement("34");
        localCodeSet.addElement("S");
        localCodeSet.addElement("35");
        localCodeSet.addElement("W");
        localCodeSet.addElement("36");
        localCodeSet.addElement("B");
        localCodeSet.addElement("37");
        localCodeSet.addElement("<");
        localCodeSet.addElement("38");
        localCodeSet.addElement("5");
        localCodeSet.addElement("39");
        localCodeSet.addElement("0");
        localCodeSet.addElement("40");
        localCodeSet.addElement(">");
        localCodeSet.addElement("41");
        localCodeSet.addElement("H");
        localCodeSet.addElement("42");
        localCodeSet.addElement("L");
        localCodeSet.addElement("43");
        localCodeSet.addElement("7");
    
        //vector for storing the Key Code of user id
        Vector <String> localKeyCode = new Vector<>(1, 1);
        String valSecPassword = localPassword;
        int localPasswordLen = valSecPassword.length();
        String localUserChar = null;
        char localPasswordChar;
        int localOrd = 0;
        int localTempCode = 0;
        int localMostPrev = 0;
        int localTempAftAdd = 0;
        String localChar = null;
        String localCode = null;
    
        /*********************************************************************************************/
        /******************************** Finding Key Code of User Id ********************************/
        /*********************************************************************************************/
    
        //////////////// Calculating value for First pair of digits of the Key code////////////////////
        // constant char ';'
        localKeyCode.addElement("23");
        // user char at 6th position
        localUserChar = localUserID.substring(5, 6).toUpperCase();
        //finding the ordinal value for it
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((23 + localOrd) > 99) {
            localCode = String.valueOf(23 + localOrd).substring(1, 3);
            localKeyCode.setElementAt(localCode, 0);
        } else
            localKeyCode.setElementAt(String.valueOf(23 + localOrd), 0);
    
        //////////////// Calculating value for Second pair of digits of the Key code////////////////////
        // constant char '>'
        localKeyCode.addElement("40");
        // user char at 2nd position
        localUserChar = localUserID.substring(1, 2).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((40 + localOrd) > 99) {
            localCode = String.valueOf(40 + localOrd).substring(1, 3);
            localKeyCode.setElementAt(localCode, 1);
        } else
            localKeyCode.setElementAt(String.valueOf(40 + localOrd), 1);
    
        //////////////// Calculating value for Third pair of digits of the Key code////////////////////
        // constant char 'F'
        localKeyCode.addElement("17");
        // user char at 3rd position
        localUserChar = localUserID.substring(2, 3).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((17 + localOrd) > 99) {
            localCode = String.valueOf(17 + localOrd).substring(1, 3);
            localKeyCode.setElementAt(localCode, 2);
        } else
            localKeyCode.setElementAt(String.valueOf(17 + localOrd), 2);
    
        //////////////// Calculating value for Fourth pair of digits of the Key code////////////////////
        // constant char '@'
        localKeyCode.addElement(String.valueOf(localOrd));
        // user char at 1st position
        localUserChar = localUserID.substring(0, 1).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if (((Integer.parseInt(localKeyCode.elementAt(3))) + localOrd)
            > 99) {
            localCode =
                String
                    .valueOf(
                        (Integer.parseInt(localKeyCode.elementAt(3))) + localOrd)
                    .substring(1, 3);
            localKeyCode.setElementAt(localCode, 3);
        } else
            localKeyCode.setElementAt(
                String.valueOf(
                    (Integer.parseInt(localKeyCode.elementAt(3))) + localOrd),
                3);
    
        //////////////// Calculating value for Fifth pair of digits of the Key code////////////////////
        // constant char 'R'
        localKeyCode.addElement("5");
        // user char at 1st position
        localUserChar = localUserID.substring(0, 1).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((5 + localOrd) > 99) {
            localCode = String.valueOf(5 + localOrd).substring(1, 3);
            localKeyCode.setElementAt(localCode, 4);
        } else
            localKeyCode.setElementAt(String.valueOf(5 + localOrd), 4);
    
        //////////////// Calculating value for Sixth pair of digits of the Key code////////////////////
        // constant char '6'
        localKeyCode.addElement("15");
        // user char at 3rd position
        localUserChar = localUserID.substring(2, 3).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((Integer.parseInt(localKeyCode.elementAt(0)) + localOrd)
            > 99) {
            localCode =
                String
                    .valueOf(
                        (Integer.parseInt(localKeyCode.elementAt(0)) + localOrd))
                    .substring(1, 3);
            localKeyCode.setElementAt(localCode, 0);
        } else
            localKeyCode.setElementAt(
                String.valueOf(
                    (Integer.parseInt(localKeyCode.elementAt(0)) + localOrd)),
                0);
    
        //////////////// Calculating value for Seventh pair of digits of the Key code////////////////////
        // constant char '?'
        localKeyCode.addElement("09");
        // user char at 6th position
        localUserChar = localUserID.substring(5, 6).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((Integer.parseInt(localKeyCode.elementAt(0)) + localOrd)
            > 99) {
            localCode =
                String
                    .valueOf(
                        (Integer.parseInt(localKeyCode.elementAt(0)) + localOrd))
                    .substring(1, 3);
            localKeyCode.setElementAt(localCode, 0);
        } else
            localKeyCode.setElementAt(
                String.valueOf(
                    (Integer.parseInt(localKeyCode.elementAt(0)) + localOrd)),
                0);
    
        //////////////// Calculating value for Eighth pair of digits of the Key code////////////////////
        // constant char 'U'
        localKeyCode.addElement("24");
        // user char at 4th position
        localUserChar = localUserID.substring(3, 4).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((Integer.parseInt(localKeyCode.elementAt(0)) + localOrd)
            > 99) {
            localCode =
                String
                    .valueOf(
                        (Integer.parseInt(localKeyCode.elementAt(0)) + localOrd))
                    .substring(1, 3);
            localKeyCode.setElementAt(localCode, 0);
        } else
            localKeyCode.setElementAt(
                String.valueOf(
                    (Integer.parseInt(localKeyCode.elementAt(0)) + localOrd)),
                0);
    
        //////////////// Calculating value for Ninth pair of digits of the Key code////////////////////
        // constant char 'M'
        localKeyCode.addElement("22");
        // user char at 5th position
        localUserChar = localUserID.substring(4, 5).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((22 + localOrd) > 99) {
            localCode = String.valueOf(22 + localOrd).substring(1, 3);
            localKeyCode.setElementAt(localCode, 8);
        } else
            localKeyCode.setElementAt(String.valueOf(22 + localOrd), 8);
    
        //////////////// Calculating value for Tenth pair of digits of the Key code////////////////////
        // constant char 'X'
        localKeyCode.addElement("20");
        // user char at 2nd position
        localUserChar = localUserID.substring(1, 2).toUpperCase();
        //finding the ordinal value for it
        localCodeSetIndex = -1;
        for (int lcl_i = 0; lcl_i < 44; lcl_i++) {
            if (localCodeSet
                .elementAt(localCodeSetIndex + 2)
                .equals(localUserChar))
                localOrd =
                    Integer.parseInt(
                        localCodeSet.elementAt(localCodeSetIndex + 1));
            localCodeSetIndex = localCodeSetIndex + 2;
        }
        //adding constant char ordinal value to that of user char. and setting the added value in the key code
        if ((20 + localOrd) > 99) {
            localCode = String.valueOf(20 + localOrd).substring(1, 3);
            localKeyCode.setElementAt(localCode, 9);
        } else
            localKeyCode.setElementAt(String.valueOf(20 + localOrd), 9);
    
        /*********************************************************************************************/
        /******************************** Decrypting the Password **************************************/
        /*********************************************************************************************/
        for (int lcl_i = 0; lcl_i < localPasswordLen; lcl_i++) {
            // getting password char 
            localPasswordChar = valSecPassword.charAt(lcl_i);
            //finding the ordinal value for it
            localCodeSetIndex = -1;
            for (int lcl_j = 0; lcl_j < 44; lcl_j++) {
                if (localCodeSet
                    .elementAt(localCodeSetIndex + 2)
                    .equals(String.valueOf(localPasswordChar)))
                    localOrd =
                        Integer.parseInt(
                            localCodeSet.elementAt(localCodeSetIndex + 1));
                localCodeSetIndex = localCodeSetIndex + 2;
            }
            if (localOrd < 43) {
                //adding the ordinal value to 43
                localTempCode = localOrd + 43;
            }
            if (localOrd >= 43) {
                //take the value as it is
                localTempCode = localOrd;
            }
            localTempAftAdd = localTempCode;
            //Subtracting the key code value at the respective position from the temp code
            localTempCode =
                localTempCode
                    - Integer.parseInt(localKeyCode.elementAt(lcl_i));
    
            //if temp code is less than zero
            if (localTempCode < 0) {
                localTempCode =
                    localTempCode
                        + Integer.parseInt(localKeyCode.elementAt(lcl_i))
                        + 43;
                localTempAftAdd = localTempCode;
                //Subtracting the key code value at the respective position from the temp code
                localTempCode =
                    localTempCode
                        - Integer.parseInt(localKeyCode.elementAt(lcl_i));
            }
    
            if (localMostPrev == localTempCode) {
                return localDecryptPassword.toString();
            }
            //if temp code is grester than 43
            if (localTempCode > 43) {
                localTempCode = localTempCode - 43;
                localTempAftAdd = localTempCode;
            }
            //finding the character value for it
            localCodeSetIndex = -1;
            for (int lcl_k = 0; lcl_k < 44; lcl_k++) {
                if (localCodeSet
                    .elementAt(localCodeSetIndex + 1)
                    .equals(String.valueOf(localTempCode)))
                    localChar = localCodeSet.elementAt(localCodeSetIndex + 2);
                localCodeSetIndex = localCodeSetIndex + 2;
            }
            //saving the encrypted character in a variable
            localDecryptPassword = localDecryptPassword.append(localChar);
            localMostPrev = localTempAftAdd;
        }
        return localDecryptPassword.toString();
    }
       
}