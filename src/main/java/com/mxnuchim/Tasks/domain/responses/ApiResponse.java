package com.mxnuchim.Tasks.domain.responses;

public class ApiResponse<T> {

    private boolean status;
    private String message;
    private int statusCode;
    private T data;

    public ApiResponse(boolean status, String message, int statusCode, T data) {
        this.status = status;
        this.message = message;
        this.statusCode = statusCode;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "Success", 200, data);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, 200, data);
    }

    public static <T> ApiResponse<T> error(int statusCode, String message) {
        return new ApiResponse<>(false, message, statusCode, null);
    }

    // getters only (no setters needed)
    public boolean isStatus() { return status; }
    public String getMessage() { return message; }
    public int getStatusCode() { return statusCode; }
    public T getData() { return data; }
}
