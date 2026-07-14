package com.example.ticketing.exceptions;

public class UserNotFound extends RuntimeException{

    public UserNotFound(){}
    public UserNotFound(String message){
        super(message);
    }
}
