package com.platinum.backend.shared;

public class ExceptionHandler {
    public static String handle(Exception e) {
        e.printStackTrace();
        return "Algo deu errado. Tente novamente mais tarde";
    }
}
