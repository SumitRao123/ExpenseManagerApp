package com.project.expenseapp.exception;


public class ItemAlreadyExistException extends RuntimeException{

    public ItemAlreadyExistException(String message){
        super(message);
    }
}
