package com.project.expenseapp.exception;

public class UserNotFoundException extends  RuntimeException{
    public UserNotFoundException(String message){
         super(message);
    }
}
