package com.cg.genai.hhccapplication.service;

import com.cg.genai.hhccapplication.dto.SupportRequestDto;
import com.cg.genai.hhccapplication.entity.SupportRequest;
import com.cg.genai.hhccapplication.repository.SupportRequestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class SupportRequestServiceTest {
    @Mock
    private SupportRequestRepository supportRequestRepository;
    @InjectMocks
    private SupportRequestService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void submitSupportRequest_success() {
        SupportRequestDto dto = new SupportRequestDto(UUID.randomUUID(), "Test Request", "Test Description", "Pending", "Test Service",LocalDateTime.now(),false,LocalDateTime.now());
        dto.setPersonName("John");
        SupportRequest entity = new SupportRequest();
        entity.setId(UUID.randomUUID());
        when(supportRequestRepository.save(any(SupportRequest.class))).thenReturn(entity);
        SupportRequestDto result = service.submitSupportRequest(dto);
        assertNotNull(result.getSupportId());
    }

    @Test
    void getAllSupportRequests_success() {
        SupportRequest entity = new SupportRequest();
        entity.setId(UUID.randomUUID());
        entity.setPersonName("John");
        when(supportRequestRepository.findAll()).thenReturn(List.of(entity));
        List<SupportRequestDto> result = service.getAllSupportRequests();
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getPersonName());
    }

    @Test
    void updateAttendStatus_success() {
        UUID id = UUID.randomUUID();
        SupportRequest entity = new SupportRequest();
        entity.setId(id);
        when(supportRequestRepository.findById(id)).thenReturn(java.util.Optional.of(entity));
        when(supportRequestRepository.save(any())).thenReturn(entity);
        String result = service.updateAttendStatus(id);
        assertTrue(result.contains("updated"));
    }
}
