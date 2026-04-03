package com.cg.genai.hhccapplication.repository;

import com.cg.genai.hhccapplication.entity.Pet;
import com.cg.genai.hhccapplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PetRepository extends JpaRepository<Pet, UUID> {
    List<Pet> findByUserOrderByCreatedAtDesc(User user);
    Optional<Pet> findByIdAndUserId(UUID id, UUID userId);
    void deleteAllByUserId(UUID userId);
}
