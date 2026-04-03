package com.cg.genai.hhccapplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.genai.hhccapplication.dto.FeedbackDto;
import com.cg.genai.hhccapplication.entity.Feedback;
import com.cg.genai.hhccapplication.service.FeedbackService;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {
    @Autowired
    private FeedbackService feedbackService;
    
   
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public FeedbackDto submitFeedback(@RequestBody FeedbackDto feedback,Authentication authentication) {
        User userDetails = (User) authentication.getPrincipal();
        String userName = userDetails.getUsername();
        System.out.println("Username::>" + userName );
        return feedbackService.submitFeedback(feedback,userName);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<FeedbackDto> getAllFeedback() {
        return feedbackService.getAllFeedback();
    }
    
    @GetMapping("/{serviceName}")
    @PreAuthorize("hasRole('ADMIN')")
    public List<FeedbackDto> getServiceWiseFeedback(@PathVariable String serviceName) {
        return feedbackService.getServiceBasedFeedback(serviceName);
    }
}
