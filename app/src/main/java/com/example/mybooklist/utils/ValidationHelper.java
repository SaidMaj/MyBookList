package com.example.mybooklist.utils;

import android.util.Patterns;

public class ValidationHelper {
    public static boolean isValidEmail(String email){
        return Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public static boolean isValidPassword(String password) {
        int passwordLength = password.length();
        String n = ".*[0-9].*";
        String a = ".*[A-Za-z].*";

        if (passwordLength <= 7 || passwordLength >=32 || password.isBlank()){
            return false;
        }

//
        if (!password.matches(n) || !password.matches(a)){
            return false;
        }


        return true;
    }

    public static boolean isValidUserName(String userName) {
        int userNameLength = userName.length();
        String a = ".*[A-Za-z].*";

        if (userNameLength <= 2 || userNameLength >=32 || userName.isBlank()){
            return false;
        }

        if(!userName.matches(a)){
            return false;
        }


        return true;
    }


    public static boolean isValidPhoneNumber(String phoneNumber)
    {
        String n = "^[0-9]{4}[0-9]{4}$";
        return  phoneNumber.matches(n);
    }


}
