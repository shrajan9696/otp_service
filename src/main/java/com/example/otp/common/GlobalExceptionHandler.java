package com.example.otp.common;

import com.example.otp.model.ApiErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     *
     * @param be
     * @return
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiErrorResponse> handleBusinessException(BusinessException be){
        ApiErrorResponse apiError = new ApiErrorResponse();
        apiError.setErrorCode(be.getErrorCode().getErrorCode());
        apiError.setErrorMessage(be.getErrorCode().getMessage());
        apiError.setStatus(be.getErrorCode().getHttpStatus());
        apiError.setTimestamp(LocalDateTime.now());
        return new ResponseEntity<>(apiError, be.getErrorCode().getHttpStatus());
    }

    /**
     *
     * @param te
     * @return
     */
    @ExceptionHandler(TechnicalException.class)
    public ResponseEntity<ApiErrorResponse> handleTechnicalException(TechnicalException te){
        ApiErrorResponse apiError = new ApiErrorResponse();
        apiError.setErrorCode(te.getErrorCode().getErrorCode());
        apiError.setErrorMessage(te.getErrorCode().getMessage());
        apiError.setStatus(te.getErrorCode().getHttpStatus());
        apiError.setTimestamp(LocalDateTime.now());
        return new ResponseEntity<>(apiError, te.getErrorCode().getHttpStatus());
    }
}
