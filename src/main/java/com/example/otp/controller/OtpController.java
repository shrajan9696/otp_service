package com.example.otp.controller;

import com.example.otp.model.OtpRequest;
import com.example.otp.model.OtpValidation;
import com.example.otp.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/otp")
public class OtpController {

    @Autowired
    OtpService otpService;

    @PostMapping("/generate")
    public ResponseEntity<?> generateOtp(@RequestBody OtpRequest otpRequest){
        return otpService.generateOtp(otpRequest);
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validateOtp(@RequestBody OtpValidation otpValidation){
        return otpService.validateOtp(otpValidation);
    }

}
