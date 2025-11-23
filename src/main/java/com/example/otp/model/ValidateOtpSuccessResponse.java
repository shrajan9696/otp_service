package com.example.otp.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Getter
@Setter
public class ValidateOtpSuccessResponse {
    private String message;
    private HttpStatusCode status;
    private LocalDateTime timestamp;
}
