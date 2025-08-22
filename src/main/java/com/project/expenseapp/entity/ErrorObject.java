package com.project.expenseapp.entity;

import lombok.Data;

import java.util.Date;

@Data
public class ErrorObject {
    private int statuscode;
    private String message;
    private Date timestamp;
}
