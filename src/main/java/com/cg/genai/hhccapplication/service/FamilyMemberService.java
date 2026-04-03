package com.cg.genai.hhccapplication.service;

import com.cg.genai.hhccapplication.dto.FamilyMemberDto;
import com.cg.genai.hhccapplication.entity.FamilyMember;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.FamilyMemberRepository;
import com.cg.genai.hhccapplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FamilyMemberService {
    @Autowired
    private FamilyMemberRepository familyMemberRepository;
    @Autowired
    private UserRepository userRepository;

    public List<FamilyMemberDto> getFamilyMembers(String userId) {
        User user = userRepository.findById(UUID.fromString(userId)).orElseThrow();
        return familyMemberRepository.findByUserOrderByCreatedAtDesc(user)
                .stream().map(this::toDto).collect(Collectors.toList());
    }
    public FamilyMemberDto getFamilyMember(String userId, String memberId) {
        Optional<FamilyMember> memberOpt = familyMemberRepository.findByIdAndUserId(
            UUID.fromString(memberId), 
            UUID.fromString(userId)
        );
        
        if (memberOpt.isEmpty()) {
            return null;
        }
        
        return toDto(memberOpt.get());
    }
    public FamilyMemberDto addFamilyMember(String userId, FamilyMemberDto dto) {
        User user = userRepository.findById(UUID.fromString(userId)).orElseThrow();
        FamilyMember member = toEntity(dto);
        member.setUser(user);
        return toDto(familyMemberRepository.save(member));
    }

    public FamilyMemberDto updateFamilyMember(String userId, String memberId, FamilyMemberDto dto) {
        FamilyMember member = familyMemberRepository.findByIdAndUserId(UUID.fromString(memberId), UUID.fromString(userId)).orElseThrow();
        // update fields
        member.setFirstName(dto.getFirstName());
        member.setLastName(dto.getLastName());
        member.setRelationship(dto.getRelationship());
        member.setDateOfBirth(dto.getDateOfBirth());
        member.setPhone(dto.getPhone());
        member.setEmergencyContact(dto.getEmergencyContact());
        member.setMedicalConditions(dto.getMedicalConditions());
        member.setSpecialRequirements(dto.getSpecialRequirements());
        member.setProfileImageUrl(dto.getProfileImageUrl());
        return toDto(familyMemberRepository.save(member));
    }

    public void deleteFamilyMember(String userId, String memberId) {
        FamilyMember member = familyMemberRepository.findByIdAndUserId(UUID.fromString(memberId), UUID.fromString(userId)).orElseThrow();
        familyMemberRepository.delete(member);
    }

    private FamilyMemberDto toDto(FamilyMember member) {
        FamilyMemberDto dto = new FamilyMemberDto();
        dto.setId(member.getId().toString());
        dto.setUserId(member.getUser().getId().toString());
        dto.setFirstName(member.getFirstName());
        dto.setLastName(member.getLastName());
        dto.setRelationship(member.getRelationship());
        dto.setDateOfBirth(member.getDateOfBirth());
        dto.setPhone(member.getPhone());
        dto.setEmergencyContact(member.getEmergencyContact());
        dto.setMedicalConditions(member.getMedicalConditions());
        dto.setSpecialRequirements(member.getSpecialRequirements());
        dto.setProfileImageUrl(member.getProfileImageUrl());
        dto.setCreatedAt(member.getCreatedAt());
        dto.setUpdatedAt(member.getUpdatedAt());
        return dto;
    }

    private FamilyMember toEntity(FamilyMemberDto dto) {
        FamilyMember member = new FamilyMember();
        member.setFirstName(dto.getFirstName());
        member.setLastName(dto.getLastName());
        member.setRelationship(dto.getRelationship());
        member.setDateOfBirth(dto.getDateOfBirth());
        member.setPhone(dto.getPhone());
        member.setEmergencyContact(dto.getEmergencyContact());
        member.setMedicalConditions(dto.getMedicalConditions());
        member.setSpecialRequirements(dto.getSpecialRequirements());
        member.setProfileImageUrl(dto.getProfileImageUrl());
        return member;
    }
}
