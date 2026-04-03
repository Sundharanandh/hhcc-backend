package com.cg.genai.hhccapplication.controller;

import com.cg.genai.hhccapplication.dto.PetDto;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.service.PetService;
import com.cg.genai.hhccapplication.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class PetControllerTest {
    @Mock
    private PetService petService;
    @Mock
    private UserService userService;
    @Mock
    private Authentication authentication;
    @InjectMocks
    private PetController controller;

    private User user;
    private PetDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(UUID.randomUUID());
        user.setUsername("testuser");
        dto = new PetDto();
        dto.setId("1");
    }

    @Test
    void getPets_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(petService.getPets("1")).thenReturn(Arrays.asList(dto));
        ResponseEntity<List<PetDto>> response = controller.getPets(authentication);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void getPets_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<List<PetDto>> response = controller.getPets(authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void getPet_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(petService.getPet(any(UUID.class))).thenReturn(dto);
        ResponseEntity<PetDto> response = controller.getPet(UUID.randomUUID(), authentication);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(dto, response.getBody());
    }

    @Test
    void getPet_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<PetDto> response = controller.getPet(UUID.randomUUID(), authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void addPet_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(petService.addPet("1", dto)).thenReturn(dto);
        ResponseEntity<PetDto> response = controller.addPet(dto, authentication);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    void addPet_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<PetDto> response = controller.addPet(dto, authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void updatePet_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(petService.updatePet("1", "1", dto)).thenReturn(dto);
        ResponseEntity<PetDto> response = controller.updatePet("1", dto, authentication);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void updatePet_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<PetDto> response = controller.updatePet("1", dto, authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void deletePet_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        doNothing().when(petService).deletePet("1", "1");
        ResponseEntity<Void> response = controller.deletePet("1", authentication);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void deletePet_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<Void> response = controller.deletePet("1", authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }
}
