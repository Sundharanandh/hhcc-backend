package com.cg.genai.hhccapplication.service;

import com.cg.genai.hhccapplication.dto.UserRegistrationDto;
import com.cg.genai.hhccapplication.entity.Role;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void registerUser_success() {
        UserRegistrationDto dto = new UserRegistrationDto();
        dto.setEmail("test@example.com");
        dto.setPassword("pass");
        when(passwordEncoder.encode(any())).thenReturn("encoded");
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));
        User user = userService.registerUser(dto);
        assertEquals("test@example.com", user.getEmail());
        assertEquals("encoded", user.getPassword());
        assertTrue(user.getRoles().contains(Role.USER));
    }

    @Test
    void findByUsername_found() {
        User user = new User();
        user.setUsername("test");
        when(userRepository.findByUsername("test")).thenReturn(Optional.of(user));
        User result = userService.findByUsername("test");
        assertEquals(user, result);
    }

    @Test
    void findByUsername_notFound() {
        when(userRepository.findByUsername("none")).thenReturn(Optional.empty());
        User result = userService.findByUsername("none");
        assertNull(result);
    }
}
