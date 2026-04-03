package com.cg.genai.hhccapplication.repository;


import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.genai.hhccapplication.entity.SupportRequest;

public interface SupportRequestRepository extends JpaRepository<SupportRequest, UUID> {
	
}
