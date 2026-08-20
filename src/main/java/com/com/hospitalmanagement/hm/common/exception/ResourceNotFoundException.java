package com.com.hospitalmanagement.hm.common.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message){
        super (message) ;
    }
}
