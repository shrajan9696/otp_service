package com.example.otp.repository;

import com.example.otp.entity.OtpAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OtpAuditRepo extends JpaRepository<OtpAuditLog, Long> {
}
