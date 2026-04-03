package com.cg.genai.hhccapplication.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.genai.hhccapplication.dto.FeedbackDto;
import com.cg.genai.hhccapplication.entity.Feedback;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.FeedbackRepository;
import com.cg.genai.hhccapplication.repository.UserRepository;

@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;
    @Autowired
    private UserRepository userepository;

    public FeedbackDto submitFeedback(FeedbackDto feedbackDto,String userName) {
    	User user=userepository.findByUsername(userName).orElseThrow(() -> new RuntimeException("User not found with userName: " + userName));
    	Feedback feedback=new Feedback();
		feedback.setFeedbackFor(feedbackDto.getFeedbackFor());
		feedback.setMessage(feedbackDto.getMessage());
		feedback.setRating(feedbackDto.getRating());
    	feedback.setSubmittedAt(LocalDateTime.now());
        feedback.setUser(user);
        feedback= feedbackRepository.save(feedback);
        feedbackDto.setFeedbackId(feedback.getId());
        return feedbackDto;
    }

    public List<FeedbackDto> getAllFeedback() {
    	return feedbackRepository.findAll().stream()
				.map(feedback -> new FeedbackDto(feedback.getId(), feedback.getFeedbackFor(), feedback.getMessage(), feedback.getRating()))
				.toList();
    }
    
    public List<FeedbackDto> getServiceBasedFeedback(String serviceName) {
        return feedbackRepository.findByFeedbackFor(serviceName).stream()
				.map(feedback -> new FeedbackDto(feedback.getId(), feedback.getFeedbackFor(), feedback.getMessage(), feedback.getRating()))
				.toList();
    }
}
