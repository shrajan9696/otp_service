package com.example.otp.service;

import com.example.otp.common.BusinessException;
import com.example.otp.common.TechnicalException;
import com.example.otp.entity.OtpAuditLog;
import com.example.otp.model.OtpRequest;
import com.example.otp.model.OtpValidation;
import com.example.otp.repository.OtpAuditRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import static com.example.otp.common.AppConstants.EMAIL_OTP_TYPE;
import static com.example.otp.common.AppConstants.MOBILE_OTP_TYPE;
import static com.example.otp.common.ErrorCodes.INVALID_OTP_TYPE;

@Service
public class OtpService {

    @Autowired
    OtpEmailService otpEmailService;

    @Autowired
    OtpMobileService otpMobileService;

    public ResponseEntity<?> generateOtp(OtpRequest otpRequest){
        String otpType = otpRequest.getOtpType();
        if(otpType.equals(MOBILE_OTP_TYPE)){
            return otpMobileService.generateOtp(otpRequest);
        }
        else if(otpType.equals(EMAIL_OTP_TYPE)){
            return otpEmailService.generateOtp(otpRequest);
        }
        else{
            throw  new BusinessException(INVALID_OTP_TYPE);
        }
    }

    public ResponseEntity<?> validateOtp(OtpValidation otpValidation){
        String otpType = otpValidation.getOtpType();
        if(otpType.equals(MOBILE_OTP_TYPE)){
            return otpMobileService.validateOtp(otpValidation);
        }
        else if(otpType.equals(EMAIL_OTP_TYPE)){
            return otpEmailService.validateOtp(otpValidation);
        }
        else{
            throw  new BusinessException(INVALID_OTP_TYPE);
        }
    }




}
