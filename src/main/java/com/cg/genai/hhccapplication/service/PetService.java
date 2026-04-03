package com.cg.genai.hhccapplication.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.genai.hhccapplication.dto.PetDto;
import com.cg.genai.hhccapplication.entity.Pet;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.PetRepository;
import com.cg.genai.hhccapplication.repository.UserRepository;

@Service
public class PetService {
    @Autowired
    private PetRepository petRepository;
    @Autowired
    private UserRepository userRepository;

    public List<PetDto> getPets(String userId) {
        User user = userRepository.findById(UUID.fromString(userId)).orElseThrow();
        return petRepository.findByUserOrderByCreatedAtDesc(user)
                .stream().map(this::toDto).collect(Collectors.toList());
    }
    public PetDto getPet(UUID petId) {
        return petRepository.findById(petId).map(this::toDto).orElseThrow(() -> new RuntimeException("Pet not found with ID: " + petId));
    }

    public PetDto addPet(String userId, PetDto dto) {
        User user = userRepository.findById(UUID.fromString(userId)).orElseThrow();
        Pet pet = toEntity(dto);
        pet.setUser(user);
        return toDto(petRepository.save(pet));
    }

    public PetDto updatePet(String userId, String petId, PetDto dto) {
        Pet pet = petRepository.findByIdAndUserId(UUID.fromString(petId), UUID.fromString(userId)).orElseThrow();
        pet.setName(dto.getName());
        pet.setSpecies(dto.getSpecies());
        pet.setBreed(dto.getBreed());
        pet.setAge(dto.getAge());
        pet.setWeight(dto.getWeight());
        pet.setColor(dto.getColor());
        pet.setMicrochipNumber(dto.getMicrochipNumber());
        pet.setMedicalConditions(dto.getMedicalConditions());
        pet.setSpecialRequirements(dto.getSpecialRequirements());
        pet.setProfileImageUrl(dto.getProfileImageUrl());
        return toDto(petRepository.save(pet));
    }

    public void deletePet(String userId, String petId) {
        Pet pet = petRepository.findByIdAndUserId(UUID.fromString(petId), UUID.fromString(userId)).orElseThrow();
        petRepository.delete(pet);
    }

    private PetDto toDto(Pet pet) {
        PetDto dto = new PetDto();
        dto.setId(pet.getId().toString());
        dto.setUserId(pet.getUser().getId().toString());
        dto.setName(pet.getName());
        dto.setSpecies(pet.getSpecies());
        dto.setBreed(pet.getBreed());
        dto.setAge(pet.getAge());
        dto.setWeight(pet.getWeight());
        dto.setColor(pet.getColor());
        dto.setMicrochipNumber(pet.getMicrochipNumber());
        dto.setMedicalConditions(pet.getMedicalConditions());
        dto.setSpecialRequirements(pet.getSpecialRequirements());
        dto.setProfileImageUrl(pet.getProfileImageUrl());
        dto.setCreatedAt(pet.getCreatedAt());
        dto.setUpdatedAt(pet.getUpdatedAt());
        return dto;
    }

    private Pet toEntity(PetDto dto) {
        Pet pet = new Pet();
        pet.setName(dto.getName());
        pet.setSpecies(dto.getSpecies());
        pet.setBreed(dto.getBreed());
        pet.setAge(dto.getAge());
        pet.setWeight(dto.getWeight());
        pet.setColor(dto.getColor());
        pet.setMicrochipNumber(dto.getMicrochipNumber());
        pet.setMedicalConditions(dto.getMedicalConditions());
        pet.setSpecialRequirements(dto.getSpecialRequirements());
        pet.setProfileImageUrl(dto.getProfileImageUrl());
        return pet;
    }
}
