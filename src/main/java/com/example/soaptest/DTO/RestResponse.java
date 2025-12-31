package com.example.soaptest.DTO;

import lombok.Data;

import java.io.Serializable;

@Data
public class RestResponse<T> implements Serializable {

    private String code;

    private String message;

    protected T responseMessage;


    public RestResponse(){

    }
}
