package com.cg.genai.hhccapplication.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;
@Data
@ToString
@Entity
@Table(name = "feedback")
public class Feedback {
    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private UUID id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;
    
    @Column(nullable = false)
    private String feedbackFor;
    
    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private int rating;


    @Column(nullable = false)
    private LocalDateTime submittedAt;
    
    // Explicit getters/setters for IDEs not running Lombok
    public UUID getId() { return this.id; }
    public void setId(UUID id) { this.id = id; }
    public User getUser() { return this.user; }
    public void setUser(User user) { this.user = user; }
    public String getFeedbackFor() { return this.feedbackFor; }
    public void setFeedbackFor(String feedbackFor) { this.feedbackFor = feedbackFor; }
    public String getMessage() { return this.message; }
    public void setMessage(String message) { this.message = message; }
    public int getRating() { return this.rating; }
    public void setRating(int rating) { this.rating = rating; }
    public LocalDateTime getSubmittedAt() { return this.submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
    

}
