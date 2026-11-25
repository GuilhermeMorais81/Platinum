package com.platinum.backend.shared;

public class ExceptionHandler {
    public static String handle(Exception e) {
        e.printStackTrace();
        return "Something went wrong. Try again later";
    }
}
