package com.cg.genai.hhccapplication.controller;

import com.cg.genai.hhccapplication.dto.AuthRequest;
import com.cg.genai.hhccapplication.dto.AuthResponse;
import com.cg.genai.hhccapplication.dto.SupportRequestDto;
import com.cg.genai.hhccapplication.dto.UserRegistrationDto;
import com.cg.genai.hhccapplication.entity.BannerImage;
import com.cg.genai.hhccapplication.entity.Role;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.UserRepository;
import com.cg.genai.hhccapplication.security.JwtUtil;
import com.cg.genai.hhccapplication.service.AdminReportService;
import com.cg.genai.hhccapplication.service.SupportRequestService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class AuthControllerTest {
    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtUtil jwtUtil;
    @Mock
    private SupportRequestService supportRequestService;
    @Mock
    private AdminReportService adminReportService;
    @Mock
    private Authentication authentication;
    @InjectMocks
    private AuthController controller;

    private User user;
    private AuthRequest authRequest;
    private UserRegistrationDto registrationDto;
    private BannerImage bannerImage;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(UUID.randomUUID());
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setRoles(Collections.singleton(Role.USER));
        authRequest = new AuthRequest();
        authRequest.setUsername("testuser");
        authRequest.setPassword("password");
        registrationDto = new UserRegistrationDto();
        registrationDto.setUsername("testuser");
        registrationDto.setEmail("test@example.com");
        registrationDto.setPassword("password");
        bannerImage = new BannerImage();
        bannerImage.setId(UUID.randomUUID());
        bannerImage.setFileName("banner.jpg");
        bannerImage.setContentType("image/jpeg");
        bannerImage.setData(new byte[]{1,2,3});
    }

    @Test
    void login_success() {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(authentication);
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(jwtUtil.generateToken(anyString())).thenReturn("token");
        AuthResponse response = controller.login(authRequest);
        assertNotNull(response);
        assertEquals("token", response.getToken());
        assertTrue(response.getRoles().contains(Role.USER));
    }

   /* @Test
    void register_success() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        String result = controller.register(registrationDto);
        assertEquals("User registered successfully", result);
    }

    @Test
    void register_usernameExists() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(user));
        String result = controller.register(registrationDto);
        assertEquals("Username already exists", result);
    }

    @Test
    void register_emailExists() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        String result = controller.register(registrationDto);
        assertEquals("Email already exists", result);
    }*/

    @Test
    void registerAdmin_success() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        String result = controller.registerAdmin(registrationDto);
        assertEquals("Admin registered successfully", result);
    }

    @Test
    void registerSupport_success() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encoded");
        String result = controller.registerSupport(registrationDto);
        assertEquals("Support registered successfully", result);
    }

    @Test
    void submitSupportRequest_success() {
        SupportRequestDto dto = new SupportRequestDto(UUID.randomUUID(), "Test Request", "Test Description", "Pending", "Test Service",LocalDateTime.now(),false,LocalDateTime.now());
        when(supportRequestService.submitSupportRequest(dto)).thenReturn(dto);
        SupportRequestDto result = controller.submitSupportRequest(dto);
        assertEquals(dto, result);
    }

    @Test
    void getAllBanners_success() {
        when(adminReportService.getAllBanners()).thenReturn(List.of(bannerImage));
        List<String> result = controller.getAllBanners();
        assertNotNull(result);
        assertTrue(result.get(0).startsWith("data:image/jpeg;base64,"));
    }

    @Test
    void getBannerById_success() {
        when(adminReportService.getAllBanners()).thenReturn(List.of(bannerImage));
        ResponseEntity<byte[]> response = controller.getBannerById(bannerImage.getId());
        assertEquals(200, response.getStatusCodeValue());
        assertArrayEquals(bannerImage.getData(), response.getBody());
        assertTrue(response.getHeaders().getFirst(HttpHeaders.CONTENT_DISPOSITION).contains(bannerImage.getFileName()));
        assertEquals(MediaType.IMAGE_JPEG, response.getHeaders().getContentType());
    }

    @Test
    void getBannerById_notFound() {
        when(adminReportService.getAllBanners()).thenReturn(Collections.emptyList());
        ResponseEntity<byte[]> response = controller.getBannerById(UUID.randomUUID());
        assertEquals(404, response.getStatusCodeValue());
    }
}
