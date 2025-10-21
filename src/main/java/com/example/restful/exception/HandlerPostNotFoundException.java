package com.example.restful.exception;

public class HandlerPostNotFoundException extends RuntimeException{
    public HandlerPostNotFoundException(String message){
        super(message);
    }
}