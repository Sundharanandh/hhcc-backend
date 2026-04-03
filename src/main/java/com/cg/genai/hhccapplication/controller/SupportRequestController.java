package com.cg.genai.hhccapplication.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.genai.hhccapplication.dto.SupportRequestDto;
import com.cg.genai.hhccapplication.service.SupportRequestService;

@RestController
@RequestMapping("/api/support")
@CrossOrigin(origins = "*")
public class SupportRequestController {
    @Autowired
    private SupportRequestService supportRequestService;

 
    
    @GetMapping()
    @PreAuthorize("hasRole('SUPPORT')")
    public List<SupportRequestDto> getAllSupportRequests() {
        return supportRequestService.getAllSupportRequests();
    }
    
    @PutMapping("/{serviceId}")
    @PreAuthorize("hasRole('SUPPORT')")
    public String updateAttendStatus(@PathVariable UUID serviceId) {
        return supportRequestService.updateAttendStatus(serviceId);
    }
}
