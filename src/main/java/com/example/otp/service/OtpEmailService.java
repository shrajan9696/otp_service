package com.example.otp.service;

import com.example.otp.model.ApiSuccessResponse;
import com.example.otp.model.OtpRequest;
import com.example.otp.model.OtpValidation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class OtpEmailService {

    public ResponseEntity<ApiSuccessResponse> generateOtp(OtpRequest otpRequest){
        ApiSuccessResponse apiSuccessResponse = new ApiSuccessResponse();
        return new ResponseEntity<>(apiSuccessResponse,HttpStatus.OK);
    }

    public ResponseEntity<?> validateOtp(OtpValidation otpValidation) {
        return new ResponseEntity<>("otp verified",HttpStatus.OK);
    }
}
