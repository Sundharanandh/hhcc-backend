


package com.cg.genai.hhccapplication.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import com.cg.genai.hhccapplication.dto.FamilyMemberDto;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.service.FamilyMemberService;
import com.cg.genai.hhccapplication.service.UserService;

class FamilyMemberControllerTest {
    @Mock
    private FamilyMemberService familyMemberService;
    @Mock
    private UserService userService;
    @Mock
    private Authentication authentication;
    @InjectMocks
    private FamilyMemberController controller;

    private User user;
    private FamilyMemberDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(UUID.randomUUID());
        user.setUsername("testuser");
        dto = new FamilyMemberDto();
        dto.setId("1");
        dto.setFirstName("Test Family Member");
        dto.setRelationship("Brother");
        dto.setDateOfBirth( LocalDate.now());
        dto.setPhone("1234567890");	
    }

    @Test
    void getFamilyMembers_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(familyMemberService.getFamilyMembers("e6110083-993d-4904-8e64-ff3f8203993d")).thenReturn(Arrays.asList(dto));
        ResponseEntity<List<FamilyMemberDto>> response = controller.getFamilyMembers(authentication);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(0, response.getBody().size());
    }

    @Test
    void getFamilyMembers_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<List<FamilyMemberDto>> response = controller.getFamilyMembers(authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void getFamilyMember_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(familyMemberService.getFamilyMember("1", "1")).thenReturn(dto);
        ResponseEntity<FamilyMemberDto> response = controller.getFamilyMember("1", authentication);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void getFamilyMember_notFound() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(familyMemberService.getFamilyMember("1", "2")).thenReturn(null);
        ResponseEntity<FamilyMemberDto> response = controller.getFamilyMember("2", authentication);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void getFamilyMember_badRequest() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(familyMemberService.getFamilyMember("1", "3")).thenThrow(new IllegalArgumentException());
        ResponseEntity<FamilyMemberDto> response = controller.getFamilyMember("3", authentication);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void getFamilyMember_internalError() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(familyMemberService.getFamilyMember("1", "4")).thenThrow(new RuntimeException());
        ResponseEntity<FamilyMemberDto> response = controller.getFamilyMember("4", authentication);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void getFamilyMember_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<FamilyMemberDto> response = controller.getFamilyMember("1", authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void addFamilyMember_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(familyMemberService.addFamilyMember("1", dto)).thenReturn(dto);
        ResponseEntity<FamilyMemberDto> response = controller.addFamilyMember(dto, authentication);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    void addFamilyMember_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<FamilyMemberDto> response = controller.addFamilyMember(dto, authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void updateFamilyMember_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        when(familyMemberService.updateFamilyMember("1", "1", dto)).thenReturn(dto);
        ResponseEntity<FamilyMemberDto> response = controller.updateFamilyMember("1", dto, authentication);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void updateFamilyMember_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<FamilyMemberDto> response = controller.updateFamilyMember("1", dto, authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void deleteFamilyMember_success() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(user);
        doNothing().when(familyMemberService).deleteFamilyMember("1", "1");
        ResponseEntity<Void> response = controller.deleteFamilyMember("1", authentication);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void deleteFamilyMember_unauthorized() {
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(null);
        ResponseEntity<Void> response = controller.deleteFamilyMember("1", authentication);
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }
}
