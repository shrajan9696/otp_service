package com.example.otp.service;

import com.example.otp.common.BusinessException;
import com.example.otp.common.OtpUtility;
import com.example.otp.common.TechnicalException;
import com.example.otp.entity.OtpAuditLog;
import com.example.otp.model.ApiSuccessResponse;
import com.example.otp.model.OtpRequest;
import com.example.otp.model.OtpValidation;
import com.example.otp.model.ValidateOtpSuccessResponse;
import com.example.otp.repository.OtpAuditRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.example.otp.common.ErrorCodes.*;

// generate otp
// send to mobile
// store otp in cache
// store otp metaData in DB
// encrypt the otp

@Service
public class OtpMobileService {

    @Autowired
    OtpUtility otpUtility;

    @Autowired
    OtpAuditRepo otpAuditRepo;

    /**
     *
     * @param otpRequest
     * @return
     */
    public ResponseEntity<ApiSuccessResponse> generateOtp(OtpRequest otpRequest){

        String mobileNo = otpRequest.getMobileNo();
        checkMobileValidations(mobileNo);

        String generatedOtp = otpUtility.generateRandomOtp();
        sendOtpToMobile(mobileNo, generatedOtp);

        OtpAuditLog otpAuditLog = new OtpAuditLog();
        otpAuditLog.setMobileNo(mobileNo);
        otpAuditLog.setEmail(otpRequest.getEmail());
        otpAuditLog.setOtpType(otpRequest.getOtpType());
        otpAuditLog.setOtp(generatedOtp);
        otpAuditLog.setCreatedBy("API");
        otpAuditLog.setCreatedAt(LocalDateTime.now());

        OtpAuditLog savedEntity = this.saveDataInDB(otpAuditLog);
        this.storeOtpInCache(generatedOtp, mobileNo, savedEntity);

        ApiSuccessResponse successResponse = new ApiSuccessResponse();
        successResponse.setOtp(generatedOtp);
        successResponse.setMessage("OTP Sent Succesfully!");
        successResponse.setStatus(HttpStatus.OK);
        successResponse.setTimestamp(LocalDateTime.now());
        return ResponseEntity.ok(successResponse);

    }

    public ResponseEntity<?> validateOtp(OtpValidation otpValidation) {
         String mobileNo = otpValidation.getMobileNo();
         String otp = otpValidation.getOtp();

         checkMobileValidations(mobileNo);
         checkOtpValidation(otp);

         String reddisKey = "OTP:MOBILE:"+mobileNo;
         String otpFromCache = otpUtility.getOtpFromCache(reddisKey);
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

    /**
     *
     * @param mobileNo
     */
    private void checkMobileValidations(String mobileNo) {
        if(mobileNo.length() != 10){
            throw new BusinessException(INVALID_MOBILE_NUMBER);
        }
    }

    private void storeOtpInCache(String generatedOtp, String mobileNo, OtpAuditLog otpAuditLog) {
        try{
            String reddisKey = "OTP:MOBILE:"+mobileNo;
            otpUtility.setOtpInCache(reddisKey, generatedOtp, 300);
            otpAuditLog.setSentStatus("SENT_SUCCESS");
            otpAuditLog.setUpdatedAt(LocalDateTime.now());
            this.saveDataInDB(otpAuditLog);
        }catch(Exception te){
            otpAuditLog.setSentStatus("SENT_FAILED");
            otpAuditLog.setUpdatedAt(LocalDateTime.now());
            this.saveDataInDB(otpAuditLog);
            throw new TechnicalException(CACHE_ERROR);
        }

    }

    private void sendOtpToMobile(String mobileNo, String generatedOtp) {
        System.out.println("Your Otp is "+ generatedOtp + " sent to mobile no "+ mobileNo);
    }

    public OtpAuditLog saveDataInDB(OtpAuditLog otpAuditLog){
        try{
            return otpAuditRepo.save(otpAuditLog);
        }catch(Exception ex){
            throw new TechnicalException(DATA_BASE_ERROR);
        }
    }

}
