package com.cg.genai.hhccapplication.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cg.genai.hhccapplication.dto.UserRegistrationDto;
import com.cg.genai.hhccapplication.entity.OtpEntity;
import com.cg.genai.hhccapplication.entity.Role;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.OtpRepo;
import com.cg.genai.hhccapplication.repository.UserRepository;
import com.cg.genai.hhccapplication.util.MailService;

import jakarta.transaction.Transactional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private MailService mailService;
    @Autowired
    private OtpRepo otpRepo;
    
    private final Random random = new Random();
    
    public User registerUser(UserRegistrationDto dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setUsername(dto.getEmail()); // Set username to email
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setPhone(dto.getPhone());
        user.setDateOfBirth(dto.getDateOfBirth());
        user.setProfileImageUrl(dto.getProfileImageUrl());
        user.setAddress(dto.getAddress() != null ? dto.getAddress() : "{}");
        user.setEmailVerified(true);
        user.setRoles(Collections.singleton(Role.USER));
        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
    
    public List<UserRegistrationDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToDto)
                .toList();
    }
    
    public UserRegistrationDto findByUserId(UUID userId) {
        return convertToDto(userRepository.findById(userId).orElse(null));
    }
    
    public void deleteUser(UUID userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            userRepository.delete(user);
        }
    }
    
    private UserRegistrationDto convertToDto(User user) {
        if (user == null) {
            return null;
        }
        UserRegistrationDto dto = new UserRegistrationDto();
        dto.setUserId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setPhone(user.getPhone());
        dto.setRoles(user.getRoles());
        dto.setDateOfBirth(user.getDateOfBirth());
        dto.setProfileImageUrl(user.getProfileImageUrl());
        dto.setAddress(user.getAddress());
        return dto;
    }
    
    @Transactional
    public Map<String, String> sendOtp(String email) {
        try {
            // Check if email already exists
            if (userRepository.findByEmail(email).isPresent()) {
                throw new RuntimeException("Email already registered");
            }
            
            // Clean up any existing OTPs for this email to avoid conflicts
            cleanupExpiredOtps(email);
            
            // Generate OTP
            String subject = "Email Verification OTP";
            int otp = generateSixDigitNumber();
            System.out.println("Generated OTP: " + otp + " for email: " + email);
            String text = "Your OTP code is: " + otp + "\n\nThis code will expire in 5 minutes.";
            
            // Send email (if mail service is configured)
            try {
                mailService.sendEmail(email, subject, text);
                System.out.println("OTP email sent successfully to: " + email);
            } catch (Exception e) {
                System.err.println("Failed to send OTP email to " + email + ": " + e.getMessage());
                // Continue with OTP generation even if email fails (for development)
            }
            
            // Save OTP to database
            OtpEntity otpEntity = new OtpEntity();
            otpEntity.setId(UUID.randomUUID()); // Explicitly set UUID
            otpEntity.setEmail(email); // Set email to avoid null constraint violation
            otpEntity.setOtpCode(String.valueOf(otp));
            otpEntity.setCreatedAt(new java.util.Date());
            otpEntity.setExpiresAt(new java.util.Date(System.currentTimeMillis() + 300000)); // 5 minutes
            
            otpEntity = otpRepo.save(otpEntity);
            
            return Map.of(
                "otpTrackId", otpEntity.getId().toString(), 
                "otpCode", otpEntity.getOtpCode()
            );
            
        } catch (Exception e) {
            System.err.println("Error in sendOtp: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to send OTP: " + e.getMessage());
        }
    }
    
    @Transactional
    public boolean verifyOtp(String otpTrackId, String otpCode) {
        try {
            if (otpTrackId == null || otpCode == null) {
                return false;
            }
            
            UUID trackId = UUID.fromString(otpTrackId);
            Optional<OtpEntity> otpOpt = otpRepo.findById(trackId);
            
            if (otpOpt.isPresent()) {
                OtpEntity otpEntity = otpOpt.get();
                
                // Check if OTP is still valid (not expired)
                if (otpEntity.getExpiresAt() != null && 
                    otpEntity.getExpiresAt().after(new java.util.Date())) {
                    
                    // Check if OTP code matches
                    if (otpEntity.getOtpCode().equals(otpCode)) {
                        // Delete the OTP after successful verification
                        otpRepo.delete(otpEntity);
                        System.out.println("OTP verified successfully for track ID: " + otpTrackId);
                        return true;
                    } else {
                        System.out.println("OTP code mismatch for track ID: " + otpTrackId);
                    }
                } else {
                    System.out.println("OTP expired for track ID: " + otpTrackId);
                    // Delete expired OTP
                    otpRepo.delete(otpEntity);
                }
            } else {
                System.out.println("OTP not found for track ID: " + otpTrackId);
            }
            
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid UUID format for OTP track ID: " + otpTrackId);
        } catch (Exception e) {
            System.err.println("Error verifying OTP: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    // Helper method to clean up expired OTPs
    @Transactional
    public void cleanupExpiredOtps(String email) {
        try {
            // If you have a method to find OTPs by email, use it
            // Otherwise, you might need to add this to your OtpRepo
            List<OtpEntity> expiredOtps = otpRepo.findByEmailAndExpiresAtBefore(email, new java.util.Date());
            if (!expiredOtps.isEmpty()) {
                otpRepo.deleteAll(expiredOtps);
                System.out.println("Cleaned up " + expiredOtps.size() + " expired OTPs for email: " + email);
            }
        } catch (Exception e) {
            System.err.println("Error cleaning up expired OTPs: " + e.getMessage());
            // Don't throw exception as this is cleanup operation
        }
    }
    
    public int generateSixDigitNumber() {
        return 100000 + random.nextInt(900000);
    }
}