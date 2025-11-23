package com.example.otp.model;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OtpRequest {
 private String mobileNo;
 private String email;
 private String otpType;
}
