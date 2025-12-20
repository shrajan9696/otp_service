package com.example.otp.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCodes {
    INVALID_OTP_TYPE("BUSS_ERR_1", "Invalid OTP Type", HttpStatus.BAD_REQUEST),
    INVALID_MOBILE_NUMBER("BUSS_ERR_2", "Invalid Mobile Number", HttpStatus.BAD_REQUEST),
    CACHE_ERROR("TECH_ERR_1", "Cache Service Error", HttpStatus.SERVICE_UNAVAILABLE),
    INVALID_OTP("BUSS_ERR_3","invalid_otp", HttpStatus.BAD_REQUEST),
    INVALID_EMAIL("BUSS_ERR_5","invalid_email", HttpStatus.BAD_REQUEST),
    OTP_MUST_BE_4_DIGIT("BUSS_ERR_4","only four digit otp allowed", HttpStatus.BAD_REQUEST),
    DATA_BASE_ERROR("TECH_ERR_2","data base connection failed", HttpStatus.SERVICE_UNAVAILABLE);

    private final String errorCode;
    private final String message;
    private final HttpStatus httpStatus;
}
