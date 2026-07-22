package com.o4tapabrato.institutemanager.exception;

public class SemesterNotFoundException extends RuntimeException {
    public SemesterNotFoundException(String message) {
        super(message);
    }
}
