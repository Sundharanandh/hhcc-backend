package com.cg.genai.hhccapplication.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cg.genai.hhccapplication.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, UUID> {
	
	@Query("SELECT f FROM Feedback f WHERE f.feedbackFor = ?1")
	List<Feedback> findByFeedbackFor(String feedbackFor);
}
