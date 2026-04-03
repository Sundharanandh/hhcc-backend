package com.cg.genai.hhccapplication.repository;

import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.genai.hhccapplication.entity.OtpEntity;

@Repository
public interface OtpRepo extends JpaRepository<OtpEntity, UUID> {
    List<OtpEntity> findByEmailAndExpiresAtBefore(String email, Date currentTime);
    List<OtpEntity> findByEmail(String email);
}