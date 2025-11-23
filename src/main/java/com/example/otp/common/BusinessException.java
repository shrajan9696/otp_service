package com.example.otp.common;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException{
    private final ErrorCodes errorCode;
    public BusinessException(ErrorCodes errorCode){
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
