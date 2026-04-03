package com.cg.genai.hhccapplication.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;


public class FeedbackDto {

	private UUID feedbackId;
	private String feedbackFor;
	private String message;
	private int rating;
	public UUID getFeedbackId() {
		return feedbackId;
	}
	public void setFeedbackId(UUID feedbackId) {
		this.feedbackId = feedbackId;
	}
	public String getFeedbackFor() {
		return feedbackFor;
	}
	public void setFeedbackFor(String feedbackFor) {
		this.feedbackFor = feedbackFor;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public FeedbackDto(UUID feedbackId, String feedbackFor, String message, int rating) {
		super();
		this.feedbackId = feedbackId;
		this.feedbackFor = feedbackFor;
		this.message = message;
		this.rating = rating;
	}
	
	
	
}
