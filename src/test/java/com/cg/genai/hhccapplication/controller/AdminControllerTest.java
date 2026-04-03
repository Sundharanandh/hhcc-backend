package com.cg.genai.hhccapplication.controller;

import com.cg.genai.hhccapplication.dto.UserDto;
import com.cg.genai.hhccapplication.entity.Role;
import com.cg.genai.hhccapplication.service.AdminReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class AdminControllerTest {
    @Mock
    private AdminReportService adminReportService;
    @Mock
    private Authentication authentication;
    @Mock
    private MultipartFile file;
    @InjectMocks
    private AdminController controller;

    private User userDetails;
    private UserDto userDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userDetails = new User("admin", "password", List.of());
        userDto = new UserDto(UUID.randomUUID(), "Username", Collections.singleton(Role.ADMIN));
    }

    /*@Test
    void getUserReports_success() {
        when(authentication.getPrincipal()).thenReturn(userDetails);
        when(adminReportService.getUserReports("admin")).thenReturn(Arrays.asList(userDto));
        List<UserDto> result = controller.getUserReports(authentication);
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(userDto, result.get(0));
    }

    @Test
    void uploadBanners_success() throws Exception {
        List<MultipartFile> files = List.of(file);
        doNothing().when(adminReportService).saveBanners(files);
        ResponseEntity<String> response = controller.uploadBanners(files);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Banners uploaded successfully", response.getBody());
    }*/

    @Test
    void uploadBanners_failure() throws Exception {
        List<MultipartFile> files = List.of(file);
        doThrow(new RuntimeException("error")).when(adminReportService).saveBanners(files);
        ResponseEntity<String> response = controller.uploadBanners(files);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertTrue(response.getBody().contains("Failed to upload banners"));
    }
}
