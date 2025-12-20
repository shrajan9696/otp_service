package com.example.otp.service;

import com.example.otp.common.BusinessException;
import com.example.otp.common.EmailService;
import com.example.otp.common.ErrorCodes;
import com.example.otp.common.OtpUtility;
import com.example.otp.model.ApiSuccessResponse;
import com.example.otp.model.OtpRequest;
import com.example.otp.model.OtpValidation;
import com.example.otp.model.ValidateOtpSuccessResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.example.otp.common.ErrorCodes.INVALID_OTP;
import static com.example.otp.common.ErrorCodes.OTP_MUST_BE_4_DIGIT;

@Service
public class OtpEmailService {

    @Autowired
    OtpUtility otpUtility;

    @Autowired
    EmailService emailService;

    public ResponseEntity<ApiSuccessResponse> generateOtp(OtpRequest otpRequest){
        String email = otpRequest.getEmail();

        /** check validations **/
        checkValidations(email);

        /** generate Otp **/
        String generatedotp = otpUtility.generateRandomOtp();

        /** save Otp to cache **/
        String reddisCache = "OTP:EMAIL"+email;
        otpUtility.setOtpInCache(reddisCache, generatedotp, 300);

        /** send Otp to email **/
        emailService.sendMail(email, "otp Request", "your otp is "+generatedotp);

        ApiSuccessResponse apiSuccessResponse = new ApiSuccessResponse();
        apiSuccessResponse.setTimestamp(LocalDateTime.now());
        apiSuccessResponse.setStatus(HttpStatus.OK);
        apiSuccessResponse.setMessage("Otp send to mail!!");
        return new ResponseEntity<>(apiSuccessResponse,HttpStatus.OK);
    }

    private void checkValidations(String email) {
        if(email == null || email.isEmpty()){
            throw  new BusinessException(ErrorCodes.INVALID_EMAIL);
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        if(!email.matches(emailRegex)){
            throw new BusinessException(ErrorCodes.INVALID_EMAIL);
        }
    }

    public ResponseEntity<?> validateOtp(OtpValidation otpValidation) {
        String email = otpValidation.getEmail();
        String otp = otpValidation.getOtp();

        /** check validations **/
        checkValidations(email);
        checkOtpValidation(otp);

        String reddisCache = "OTP:EMAIL"+email;
        String otpFromCache = otpUtility.getOtpFromCache(reddisCache);
        ValidateOtpSuccessResponse validateOtpSuccessResponse = new ValidateOtpSuccessResponse();
        if(otp.equals(otpFromCache)){
            validateOtpSuccessResponse.setMessage("otp verified succesfully");
            validateOtpSuccessResponse.setStatus(HttpStatus.OK);
            validateOtpSuccessResponse.setTimestamp(LocalDateTime.now());
        }else{
            throw new BusinessException(INVALID_OTP);
        }
        return ResponseEntity.status(HttpStatus.OK).body(validateOtpSuccessResponse);
    }

    private void checkOtpValidation(String otp) {
        if(!otp.matches("\\d{4}")){
            throw new BusinessException(OTP_MUST_BE_4_DIGIT);
        }
    }
}
