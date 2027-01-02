package com.Mart.demo.exceptions;

public class userNotFound extends RuntimeException {
    public userNotFound(String message){
        super(message);
    }
}
