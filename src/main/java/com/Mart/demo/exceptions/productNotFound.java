package com.Mart.demo.exceptions;

public class productNotFound extends RuntimeException {
    public productNotFound(String message){
        super(message);
    }
}
