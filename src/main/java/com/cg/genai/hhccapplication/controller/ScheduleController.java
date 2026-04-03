package com.cg.genai.hhccapplication.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.genai.hhccapplication.dto.ScheduleDto;
import com.cg.genai.hhccapplication.service.ScheduleService;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "*")
public class ScheduleController {
    @Autowired
    private ScheduleService scheduleService;
    
    

    @PreAuthorize("hasRole('USER')")
    @PostMapping
    public ResponseEntity<ScheduleDto> createSchedule(@RequestBody ScheduleDto schedule,Authentication authentication) {
    	User userDetails = (User) authentication.getPrincipal();
        String userName = userDetails.getUsername();
        return ResponseEntity.ok(scheduleService.createSchedule(schedule, userName));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public ResponseEntity<List<ScheduleDto>> getSchedulesByUserId(Authentication authentication) {
    	User userDetails = (User) authentication.getPrincipal();
        String userName = userDetails.getUsername();
        return ResponseEntity.ok(scheduleService.getSchedulesByUserId(userName));
    }
    
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{id}")
    public ResponseEntity<ScheduleDto> getSchedulesByScheduleId(@PathVariable UUID id) {
        return ResponseEntity.ok(scheduleService.getSchedulesByScheduleId(id));
    }

    @PreAuthorize("hasRole('USER')")
    @PutMapping("/{id}")
    public ResponseEntity<ScheduleDto> updateSchedule(@PathVariable String id,@RequestBody ScheduleDto scheduledto,Authentication authentication) {
    	User userDetails = (User) authentication.getPrincipal();
        String userName = userDetails.getUsername();
        scheduledto.setId(UUID.fromString(id));
        return ResponseEntity.ok(scheduleService.createSchedule(scheduledto, userName));
    }

    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{id}")
    public void deleteSchedule(@PathVariable UUID id) {
        scheduleService.deleteSchedule(id);
    }
}
