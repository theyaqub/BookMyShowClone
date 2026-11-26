package com.alpha.customerService.exception;


public class SeatAlreadyLockedException extends RuntimeException {

    public SeatAlreadyLockedException(String message) {
        super(message);
    }
}