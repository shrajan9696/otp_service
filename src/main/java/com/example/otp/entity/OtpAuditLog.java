package com.example.otp.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name="otp_audit_log")
public class OtpAuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name="mobileNo")
    private String mobileNo;

    @Column(name="email")
    private String email;

    @Column(name = "otp_type")
    private String otpType;

    @Column(name = "otp")
    private String otp;

    // SENT_SUCCESS / SENT_FAILED
    @Column(name = "sent_status")
    private String sentStatus;

    // VERIFIED_SUCCESS / VERIFIED_FAILED / NOT_VERIFIED
    @Column(name = "verified_status")
    private String verifiedStatus;

    @Column(name = "failure_reason", columnDefinition = "TEXT")
    private String failureReason;

    @Column(name = "created_by")
    private String createdBy;          // e.g., "SYSTEM"

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "verified_at")
    private LocalDateTime verifiedAt;

    @Column(name = "ip_address")
    private String ipAddress;           // client IP address

}
