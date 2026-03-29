package com.demo.spring.exceptions;


import com.demo.spring.util.ResponseMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//catch all the exception - global exception handler
//acts as an interface
@RestControllerAdvice
public class MyExceptionHandler {

//    like a catch only handle runtime
    @ExceptionHandler(EmpResourceException.class)
    public ResponseEntity<ResponseMessage> handle(EmpResourceException e){

        return ResponseEntity.status(400).body(new ResponseMessage(e.getMessage()));
    }
}



