package com.bookloop.bookloop_api.service.exceptions;

public class DatabaseException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    public DatabaseException(String message) {
        super(message);
    }
}
