package com.cg.genai.hhccapplication.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cg.genai.hhccapplication.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, UUID> {
	
    @Query("SELECT s FROM Schedule s WHERE s.user.username = :username")
	List<Schedule> findByUser(String username);

}
