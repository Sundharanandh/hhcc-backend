package com.cg.genai.hhccapplication.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pets")
public class Pet extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    private String species;

    @Column(length = 100)
    private String breed;

    private Integer age;

    @Column(precision = 5, scale = 2)
    private BigDecimal weight;

    @Column(length = 50)
    private String color;

    @Column(length = 50)
    private String microchipNumber;

    @Column(columnDefinition = "TEXT")
    private String medicalConditions;

    @Column(columnDefinition = "TEXT")
    private String specialRequirements;

    @Column(length = 500)
    private String profileImageUrl;

    // Explicit getters/setters for IDEs not running Lombok
    public User getUser() { return this.user; }
    public void setUser(User user) { this.user = user; }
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
}