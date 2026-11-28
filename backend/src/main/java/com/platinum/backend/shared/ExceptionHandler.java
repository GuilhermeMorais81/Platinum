package com.platinum.backend.shared;

public class ExceptionHandler {
    public static String handle(Exception e) {
        System.out.println(e.getMessage());
        return "Something went wrong. Try again later";
    }
}
