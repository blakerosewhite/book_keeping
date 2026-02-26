package com.bookKeeping.bookKeeping.exception;

import java.time.LocalDateTime;

public class ErrorDetails {

    private LocalDateTime timestamp;
    private String message;
    private String path;
    private String error;

    public ErrorDetails() {
    }


    /*

        ErrorDetails errorDetails = new ErrorDetails(
                LocalDateTime.now(),
                exception.getMessage(),
                webRequest.getDescription(false),
                "NAME_NOT_FOUND");
     */
    public ErrorDetails(LocalDateTime timestamp, String message, String path,String errorCode) {
        this.error = errorCode;
        this.path = path;
        this.message = message;
        this.timestamp = timestamp;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getError() {
        return error;
    }

    public void setErrorCode(String errorCode) {
        this.error = errorCode;
    }
}
