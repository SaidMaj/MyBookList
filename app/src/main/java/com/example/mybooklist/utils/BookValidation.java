package com.example.mybooklist.utils;

public class BookValidation {
    public static boolean validateString(String s){
        return s.isBlank();
    }
    public static boolean containsNumbers(String s){
        return s.matches(".*[0-9].*");
    }

}
