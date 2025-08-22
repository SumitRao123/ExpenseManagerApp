package com.project.expenseapp.exception;

import com.project.expenseapp.entity.ErrorObject;
import org.springframework.boot.web.error.Error;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<ErrorObject> handleExceptionNotFound(ExpenseNotFoundException exception){
        ErrorObject errorObject = new ErrorObject();
        errorObject.setStatuscode(HttpStatus.NOT_FOUND.value());
        errorObject.setMessage(exception.getMessage());
        errorObject.setTimestamp(new Date());
        return new ResponseEntity<>(errorObject,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentMismatchException.class)
    public ResponseEntity<ErrorObject> handleExceptionNotFound(MethodArgumentMismatchException exception){
         ErrorObject errorObject  = new ErrorObject();
         errorObject.setTimestamp(new Date());
         errorObject.setMessage(exception.getMessage());
         errorObject.setStatuscode(HttpStatus.BAD_REQUEST.value());

         return new ResponseEntity<>(errorObject,HttpStatus.BAD_REQUEST);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String,Object> mp = new HashMap<>();
        mp.put("status",HttpStatus.BAD_REQUEST);
//        mp.put("message",ex.getMessage());
        mp.put("timestamp", new Date());
        List<String> errors = ex.getBindingResult().getFieldErrors().stream().map(x->x.getDefaultMessage()).collect(Collectors.toList());
        mp.put("message",errors);
        return new ResponseEntity<>(mp,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ItemAlreadyExistException.class)
    public ResponseEntity<ErrorObject> handleException(ItemAlreadyExistException e){
         ErrorObject errorObject = new ErrorObject();
         errorObject.setStatuscode(HttpStatus.CONFLICT.value());
         errorObject.setTimestamp(new Date());
         errorObject.setMessage(e.getMessage());
         return new ResponseEntity<>(errorObject,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorObject> handleException(UserNotFoundException exception){
         ErrorObject errorObject = new ErrorObject();
         errorObject.setMessage(exception.getMessage());
         errorObject.setStatuscode(HttpStatus.NOT_FOUND.value());
         errorObject.setTimestamp(new Date());
         return new ResponseEntity<>(errorObject,HttpStatus.NOT_FOUND);
    }
}
