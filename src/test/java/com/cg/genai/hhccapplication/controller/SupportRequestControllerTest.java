package com.cg.genai.hhccapplication.controller;

import com.cg.genai.hhccapplication.dto.SupportRequestDto;
import com.cg.genai.hhccapplication.service.SupportRequestService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SupportRequestControllerTest {
    @Mock
    private SupportRequestService supportRequestService;
    @InjectMocks
    private SupportRequestController controller;

    private SupportRequestDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        dto = new SupportRequestDto(UUID.randomUUID(), "Test Request", "Test Description", "Pending", "Test Service",LocalDateTime.now(),false,LocalDateTime.now());
    }

    @Test
    void getAllSupportRequests_success() {
        when(supportRequestService.getAllSupportRequests()).thenReturn(Arrays.asList(dto));
        List<SupportRequestDto> result = controller.getAllSupportRequests();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }

    @Test
    void updateAttendStatus_success() {
        UUID id = UUID.randomUUID();
        when(supportRequestService.updateAttendStatus(id)).thenReturn("Updated");
        String result = controller.updateAttendStatus(id);
        assertEquals("Updated", result);
    }
}
