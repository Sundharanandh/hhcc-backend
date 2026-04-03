package com.cg.genai.hhccapplication.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cg.genai.hhccapplication.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    @Query("SELECT p FROM Payment p WHERE p.user.username = :username")
	List<Payment> findByUserName(String username);
    
    @Query("SELECT p FROM Payment p WHERE p.scheduleId = :scheduleId")
   Optional<Payment> findByScheduleId(UUID scheduleId);
}
