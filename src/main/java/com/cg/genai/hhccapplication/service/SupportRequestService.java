package com.cg.genai.hhccapplication.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.genai.hhccapplication.dto.SupportRequestDto;
import com.cg.genai.hhccapplication.entity.SupportRequest;
import com.cg.genai.hhccapplication.repository.SupportRequestRepository;

@Service
public class SupportRequestService {
    @Autowired
    private SupportRequestRepository supportRequestRepository;

    public SupportRequestDto submitSupportRequest(SupportRequestDto request) {
    	SupportRequest supportRequest = new SupportRequest();
    	 supportRequest.setPersonName(request.getPersonName());
    	 supportRequest.setContactEmail(request.getContactEmail());
    	 supportRequest.setContactPhone(request.getContactPhone());
    	 supportRequest.setMessage(request.getMessage());
    	 supportRequest.setRequestedAt(LocalDateTime.now());
    	 supportRequest.setAtteneded(false);
    	 supportRequest.setAttendedDate(LocalDateTime.now());
    	 supportRequest= supportRequestRepository.save(supportRequest);
    	 request.setSupportId(supportRequest.getId());
    	 return request;
    }

    public List<SupportRequestDto> getAllSupportRequests() {
        return supportRequestRepository.findAll().stream()
				.map(request -> new SupportRequestDto(
						request.getId(),
						request.getPersonName(),
						request.getContactEmail(),
						request.getContactPhone(),
						request.getMessage(),
						request.getRequestedAt(),
						request.isAtteneded(),
						request.getAttendedDate()))
				.toList();
    }
    public String updateAttendStatus(UUID id) {
    	SupportRequest request = supportRequestRepository.findById(id).orElseThrow(() -> new RuntimeException("Support request not found with ID: " + id));
    	request.setAtteneded(true);
    	request.setAttendedDate(LocalDateTime.now());
         supportRequestRepository.save(request);
         return "Support request with ID " + id + " has been updated.";
    }
}
