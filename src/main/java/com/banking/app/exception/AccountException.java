package com.banking.app.exception;

/**
 * AccountException - Custom exception for account-related operations
 */
public class AccountException extends RuntimeException {

    private String errorCode;

    public AccountException(String message) {
        super(message);
        this.errorCode = "ACCOUNT_ERROR";
    }

    public AccountException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public AccountException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}

