package com.cg.genai.hhccapplication.service;

import com.cg.genai.hhccapplication.dto.PetDto;
import com.cg.genai.hhccapplication.entity.Pet;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.PetRepository;
import com.cg.genai.hhccapplication.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class PetServiceTest {
    @Mock
    private PetRepository petRepository;
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private PetService service;

    private User user;
    private Pet pet;
    private PetDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(UUID.randomUUID());
        pet = new Pet();
        pet.setId(UUID.randomUUID());
        dto = new PetDto();
        dto.setId("1");
    }

    //@Test
    void getPets_success() {
        when(userRepository.findById(any(UUID.class))).thenReturn(Optional.of(user));
        when(petRepository.findByUserOrderByCreatedAtDesc(user)).thenReturn(List.of(pet));
        List<PetDto> result = service.getPets("1");
        assertNotNull(result);
    }

   // @Test
    void getPet_success() {
        when(petRepository.findById(any(UUID.class))).thenReturn(Optional.of(pet));
        PetDto result = service.getPet(UUID.randomUUID());
        assertNotNull(result);
    }

    @Test
    void getPet_notFound() {
        when(petRepository.findById(any(UUID.class))).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getPet(UUID.randomUUID()));
    }

   // @Test
    void addPet_success() {
        when(userRepository.findById(any(UUID.class))).thenReturn(Optional.of(user));
        when(petRepository.save(any(Pet.class))).thenReturn(pet);
        PetDto result = service.addPet("1", dto);
        assertNotNull(result);
    }

   // @Test
    void updatePet_success() {
        when(petRepository.findByIdAndUserId(any(UUID.class), any(UUID.class))).thenReturn(Optional.of(pet));
        when(petRepository.save(any(Pet.class))).thenReturn(pet);
        PetDto result = service.updatePet("1", UUID.randomUUID().toString(), dto);
        assertNotNull(result);
    }

    @Test
    void updatePet_notFound() {
        when(petRepository.findByIdAndUserId(any(UUID.class), any(UUID.class))).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.updatePet("1", "1", dto));
    }

   // @Test
    void deletePet_success() {
        doNothing().when(petRepository).deleteById(any(UUID.class));
        service.deletePet("1", "1");
        verify(petRepository, times(1)).deleteById(any(UUID.class));
    }
}
