package com.cg.genai.hhccapplication.controller;

import com.cg.genai.hhccapplication.dto.FeedbackDto;
import com.cg.genai.hhccapplication.service.FeedbackService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class FeedbackControllerTest {
    @Mock
    private FeedbackService feedbackService;
    @Mock
    private Authentication authentication;
    @InjectMocks
    private FeedbackController controller;

    private FeedbackDto feedbackDto;
    private User userDetails;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        feedbackDto = new FeedbackDto(UUID.randomUUID(), "PetService","very good service", 5);
        userDetails = new User("testuser", "password", List.of());
    }

    @Test
    void submitFeedback_success() {
        when(authentication.getPrincipal()).thenReturn(userDetails);
        when(feedbackService.submitFeedback(any(FeedbackDto.class), eq("testuser"))).thenReturn(feedbackDto);
        FeedbackDto result = controller.submitFeedback(feedbackDto, authentication);
        assertNotNull(result);
        assertEquals(feedbackDto, result);
    }

    @Test
    void getAllFeedback_success() {
        when(feedbackService.getAllFeedback()).thenReturn(Arrays.asList(feedbackDto));
        List<FeedbackDto> result = controller.getAllFeedback();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(feedbackDto, result.get(0));
    }

    @Test
    void getServiceWiseFeedback_success() {
        when(feedbackService.getServiceBasedFeedback("TestService")).thenReturn(Arrays.asList(feedbackDto));
        List<FeedbackDto> result = controller.getServiceWiseFeedback("TestService");
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(feedbackDto, result.get(0));
    }
}
