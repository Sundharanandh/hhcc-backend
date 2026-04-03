package com.cg.genai.hhccapplication.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@Entity
@Table(name = "support_request")
public class SupportRequest {
    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private UUID id;
    
    @Column(nullable = false)
    private String personName;
    
    @Column(nullable = false)
    private String contactEmail;
    
    @Column(nullable = false)
    private String contactPhone;

    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
    
    @Column(nullable = false)
    private boolean atteneded;
    
    @Column(nullable = true)
    private LocalDateTime attendedDate;
    
    // Explicit getters/setters for IDEs not running Lombok
    public UUID getId() { return this.id; }
    public void setId(UUID id) { this.id = id; }
    public String getPersonName() { return this.personName; }
    public void setPersonName(String personName) { this.personName = personName; }
    public String getContactEmail() { return this.contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getContactPhone() { return this.contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public String getMessage() { return this.message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getRequestedAt() { return this.requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    public boolean isAtteneded() { return this.atteneded; }
    public void setAtteneded(boolean atteneded) { this.atteneded = atteneded; }
    public LocalDateTime getAttendedDate() { return this.attendedDate; }
    public void setAttendedDate(LocalDateTime attendedDate) { this.attendedDate = attendedDate; }
    

}
