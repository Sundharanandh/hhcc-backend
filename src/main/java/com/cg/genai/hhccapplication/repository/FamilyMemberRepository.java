package com.cg.genai.hhccapplication.repository;

import com.cg.genai.hhccapplication.entity.FamilyMember;
import com.cg.genai.hhccapplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FamilyMemberRepository extends JpaRepository<FamilyMember, UUID> {
    List<FamilyMember> findByUserOrderByCreatedAtDesc(User user);
    Optional<FamilyMember> findByIdAndUserId(UUID id, UUID userId);
    @Query("SELECT fm FROM FamilyMember fm WHERE fm.user.id = :userId AND fm.emergencyContact = true")
    List<FamilyMember> findEmergencyContactsByUserId(@Param("userId") UUID userId);
    void deleteAllByUserId(UUID userId);
}
