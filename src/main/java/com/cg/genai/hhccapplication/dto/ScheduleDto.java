package com.cg.genai.hhccapplication.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class ScheduleDto {

	private UUID id;
    private String scheduleType; 
    private String entityName;
    private UUID entityId; 
    private LocalDateTime pickupTime;
    private LocalDateTime dropoffTime;
    private String pickupAddress;
    private String dropoffAddress;
    private Double amount;
    private LocalDateTime createdAt;

    // Explicit getters/setters for IDEs not running Lombok
    public UUID getId() { return this.id; }
    public void setId(UUID id) { this.id = id; }
    public String getScheduleType() { return this.scheduleType; }
    public void setScheduleType(String scheduleType) { this.scheduleType = scheduleType; }
    public String getEntityName() { return this.entityName; }
    public void setEntityName(String entityName) { this.entityName = entityName; }
    public UUID getEntityId() { return this.entityId; }
    public void setEntityId(UUID entityId) { this.entityId = entityId; }
    public LocalDateTime getPickupTime() { return this.pickupTime; }
    public void setPickupTime(LocalDateTime pickupTime) { this.pickupTime = pickupTime; }
    public LocalDateTime getDropoffTime() { return this.dropoffTime; }
    public void setDropoffTime(LocalDateTime dropoffTime) { this.dropoffTime = dropoffTime; }
    public String getPickupAddress() { return this.pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
    public String getDropoffAddress() { return this.dropoffAddress; }
    public void setDropoffAddress(String dropoffAddress) { this.dropoffAddress = dropoffAddress; }
    public Double getAmount() { return this.amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public LocalDateTime getCreatedAt() { return this.createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}