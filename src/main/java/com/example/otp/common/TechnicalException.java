package com.example.otp.common;

import lombok.Getter;

@Getter
public class TechnicalException extends RuntimeException{
    private final ErrorCodes errorCode;
    public TechnicalException(ErrorCodes errorCode){
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
