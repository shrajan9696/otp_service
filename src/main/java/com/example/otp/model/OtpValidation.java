package com.example.otp.model;

import lombok.Data;

@Data
public class OtpValidation {
    private String otp;
    private String otpType;
    private String email;
    private String mobileNo;

}
