package com.demo.spring.exceptions;

public class EmpFoundException extends EmpResourceException{
    public EmpFoundException() {
    }

    public EmpFoundException(String message) {
        super(message);
    }
}
