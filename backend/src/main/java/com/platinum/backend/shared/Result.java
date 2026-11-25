package com.platinum.backend.shared;

public class Result<T> {
    private final T value;
    private final String errorMsg;
    private final boolean isSuccess;

    private Result(T value, String errorMsg, boolean isSuccess) {
        this.value = value;
        this.errorMsg = errorMsg;
        this.isSuccess = isSuccess;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public boolean isFailure() {
        return !isSuccess;
    }

    public T getValue() {
        if (isSuccess()) {
            return value;
        }
        throw new IllegalStateException("Cannot access value from a Failure result");
    }

    public String getErrorMsg() {
        if (isFailure()) {
            return errorMsg;
        }
        throw new IllegalStateException("Cannot access errorMsg from a Success result");
    }

    public static <T> Result<T> success(T value) {
        return new Result<>(value, null, true);
    }

    public static <T> Result<T> failure(String errorMsg) {
        return new Result<>(null, errorMsg, false);
    }
}