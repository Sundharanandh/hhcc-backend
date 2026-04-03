package com.cg.genai.hhccapplication.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;


public class SupportRequestDto {

	private UUID supportId;
	private String personName;
	private String contactEmail;
	private String contactPhone;
	private String message;
	private LocalDateTime requestedAt;
	private boolean atteneded;
	 private LocalDateTime attendedDate;
	 public UUID getSupportId() {
		 return supportId;
	 }
	 public void setSupportId(UUID supportId) {
		 this.supportId = supportId;
	 }
	 public String getPersonName() {
		 return personName;
	 }
	 public void setPersonName(String personName) {
		 this.personName = personName;
	 }
	 public String getContactEmail() {
		 return contactEmail;
	 }
	 public void setContactEmail(String contactEmail) {
		 this.contactEmail = contactEmail;
	 }
	 public String getContactPhone() {
		 return contactPhone;
	 }
	 public void setContactPhone(String contactPhone) {
		 this.contactPhone = contactPhone;
	 }
	 public String getMessage() {
		 return message;
	 }
	 public void setMessage(String message) {
		 this.message = message;
	 }
	 public LocalDateTime getRequestedAt() {
		 return requestedAt;
	 }
	 public void setRequestedAt(LocalDateTime requestedAt) {
		 this.requestedAt = requestedAt;
	 }
	 public boolean isAtteneded() {
		 return atteneded;
	 }
	 public void setAtteneded(boolean atteneded) {
		 this.atteneded = atteneded;
	 }
	 public LocalDateTime getAttendedDate() {
		 return attendedDate;
	 }
	 public void setAttendedDate(LocalDateTime attendedDate) {
		 this.attendedDate = attendedDate;
	 }
	 
	 public SupportRequestDto(UUID supportId, String personName, String contactEmail, String contactPhone,
			String message, LocalDateTime requestedAt, boolean atteneded, LocalDateTime attendedDate) {
}
}