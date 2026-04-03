package com.cg.genai.hhccapplication.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.cg.genai.hhccapplication.dto.FeedbackDto;
import com.cg.genai.hhccapplication.entity.Feedback;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.FeedbackRepository;
import com.cg.genai.hhccapplication.repository.UserRepository;

class FeedbackServiceTest {
    @Mock
    private FeedbackRepository feedbackRepository;
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private FeedbackService service;

    private User user;
    private Feedback feedback;
    private FeedbackDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(UUID.randomUUID());
        user.setUsername("testuser");
        feedback = new Feedback();
        feedback.setId(UUID.randomUUID());
        dto = new FeedbackDto(UUID.randomUUID(), "PetService","very good service", 5);
    }

    //@Test
    void submitFeedback_success() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(user));
        when(feedbackRepository.save(any(Feedback.class))).thenReturn(feedback);
        FeedbackDto result = service.submitFeedback(dto, "testuser");
        assertEquals(1L, result.getFeedbackId());
    }

    @Test
    void submitFeedback_userNotFound() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.submitFeedback(dto, "nouser"));
    }

    @Test
    void getAllFeedback_success() {
        feedback.setFeedbackFor("service");
        feedback.setMessage("msg");
        feedback.setRating(5);
        when(feedbackRepository.findAll()).thenReturn(List.of(feedback));
        List<FeedbackDto> result = service.getAllFeedback();
        assertEquals(1, result.size());
        assertEquals("service", result.get(0).getFeedbackFor());
    }
}
