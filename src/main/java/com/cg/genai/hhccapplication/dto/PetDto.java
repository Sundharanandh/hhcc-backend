package com.cg.genai.hhccapplication.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetDto {
    private String id;
    private String userId;
    private String name;
    private String species;
    private String breed;
    private Integer age;
    private BigDecimal weight;
    private String color;
    private String microchipNumber;
    private String medicalConditions;
    private String specialRequirements;
    private String profileImageUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Explicit getters/setters for IDEs that don't run Lombok
    public String getId() { return this.id; }
    public void setId(String id) { this.id = id; }
    public String getUserId() { return this.userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }
    public String getSpecies() { return this.species; }
    public void setSpecies(String species) { this.species = species; }
    public String getBreed() { return this.breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public Integer getAge() { return this.age; }
    public void setAge(Integer age) { this.age = age; }
    public BigDecimal getWeight() { return this.weight; }
    public void setWeight(BigDecimal weight) { this.weight = weight; }
    public String getColor() { return this.color; }
    public void setColor(String color) { this.color = color; }
    public String getMicrochipNumber() { return this.microchipNumber; }
    public void setMicrochipNumber(String microchipNumber) { this.microchipNumber = microchipNumber; }
    public String getMedicalConditions() { return this.medicalConditions; }
    public void setMedicalConditions(String medicalConditions) { this.medicalConditions = medicalConditions; }
    public String getSpecialRequirements() { return this.specialRequirements; }
    public void setSpecialRequirements(String specialRequirements) { this.specialRequirements = specialRequirements; }
    public String getProfileImageUrl() { return this.profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }
    public LocalDateTime getCreatedAt() { return this.createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return this.updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}