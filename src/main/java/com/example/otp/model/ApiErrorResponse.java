package com.example.otp.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiErrorResponse {
    private String errorCode;
    private String errorMessage;
    private HttpStatus status;
    private LocalDateTime timestamp;
}
