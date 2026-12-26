package com.redx.BookMyShow.service;

public class ProfileConflictException extends RuntimeException {
    public ProfileConflictException(String message){
        super(message);
    }
}
