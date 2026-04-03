package com.cg.genai.hhccapplication.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "family_members")
public class FamilyMember extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, length = 50)
    private String relationship;

    private LocalDate dateOfBirth;

    @Column(length = 20)
    private String phone;

    private Boolean emergencyContact = false;

    @Column(columnDefinition = "TEXT")
    private String medicalConditions;

    @Column(columnDefinition = "TEXT")
    private String specialRequirements;

    @Column(length = 500)
    private String profileImageUrl;
    
   

    public FamilyMember() {
		super();
		this.user = user;
		this.firstName = firstName;
		this.lastName = lastName;
		this.relationship = relationship;
		this.dateOfBirth = dateOfBirth;
		this.phone = phone;
		this.emergencyContact = emergencyContact;
		this.medicalConditions = medicalConditions;
		this.specialRequirements = specialRequirements;
		this.profileImageUrl = profileImageUrl;
	}
	// Explicit getters/setters for IDEs that don't run Lombok
    public String getFirstName() { return this.firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return this.lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getRelationship() { return this.relationship; }
    public void setRelationship(String relationship) { this.relationship = relationship; }
    public LocalDate getDateOfBirth() { return this.dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getPhone() { return this.phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Boolean getEmergencyContact() { return this.emergencyContact; }
    public void setEmergencyContact(Boolean emergencyContact) { this.emergencyContact = emergencyContact; }
    public String getMedicalConditions() { return this.medicalConditions; }
    public void setMedicalConditions(String medicalConditions) { this.medicalConditions = medicalConditions; }
    public String getSpecialRequirements() { return this.specialRequirements; }
    public void setSpecialRequirements(String specialRequirements) { this.specialRequirements = specialRequirements; }
    public String getProfileImageUrl() { return this.profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }
    public User getUser() { return this.user; }
    public void setUser(User user) { this.user = user; }
}