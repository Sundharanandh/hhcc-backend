package com.cg.genai.hhccapplication.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.genai.hhccapplication.dto.AuthRequest;
import com.cg.genai.hhccapplication.dto.AuthResponse;
import com.cg.genai.hhccapplication.dto.SupportRequestDto;
import com.cg.genai.hhccapplication.dto.UserRegistrationDto;
import com.cg.genai.hhccapplication.entity.BannerImage;
import com.cg.genai.hhccapplication.entity.Role;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.UserRepository;
import com.cg.genai.hhccapplication.security.JwtUtil;
import com.cg.genai.hhccapplication.service.AdminReportService;
import com.cg.genai.hhccapplication.service.SupportRequestService;
import com.cg.genai.hhccapplication.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private SupportRequestService supportRequestService;
    
    @Autowired
    private AdminReportService adminReportService;
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        User user=userRepository.findByUsername(request.getUsername())
				.orElseThrow(() -> new RuntimeException("User not found"));
        String subject=user.getId()+":"+user.getUsername();
        String token = jwtUtil.generateToken(subject);
        return new AuthResponse(token,user.getRoles());
    }
    
    
    
 /*   @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Username already exists";
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Collections.singleton(Role.USER));
        userRepository.save(user);
        return "User registered successfully";
    }*/

    @PostMapping("/add-support")
    public SupportRequestDto submitSupportRequest(@RequestBody SupportRequestDto request) {
        return supportRequestService.submitSupportRequest(request);
        
        }
    @PostMapping("/email-verify")
    public ResponseEntity<Map<String,String>> emailVerifyWithOtp(@RequestBody String email) {
		JSONObject jsonEmail = new JSONObject(email);
		String emailStr = jsonEmail.getString("email");
        if (userRepository.findByEmail(emailStr).isPresent()) {
        	throw new RuntimeException("Email already exists");
        }
		return ResponseEntity.ok( userService.sendOtp(emailStr));
	}
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegistrationDto request) {
        try {
            // Verify OTP first
            if (request.getOtpTrackId() != null && request.getOtpCode() != null) {
                if (!userService.verifyOtp(request.getOtpTrackId(), request.getOtpCode())) {
                    return ResponseEntity.badRequest().body("Invalid or expired OTP");
                }
            } else {
                return ResponseEntity.badRequest().body("OTP verification required");
            }
            
            // Check if user already exists
            if (userRepository.findByEmail(request.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Email already registered");
            }
            
            // Create new user
            User user = new User();
            user.setUsername(request.getEmail());
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setFirstName(request.getFirstName());
            user.setLastName(request.getLastName());
            user.setPhone(request.getPhone());
            user.setDateOfBirth(request.getDateOfBirth());
            user.setProfileImageUrl(request.getProfileImageUrl());
            user.setEmailVerified(true);
            user.setAddress(request.getAddress() != null ? request.getAddress() : "{}");
            user.setRoles(Collections.singleton(Role.USER));
            
            userRepository.save(user);
            
            return ResponseEntity.ok("User registered successfully");
            
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Registration failed: " + e.getMessage());
        }
    }
    
    @PostMapping("/register-admin")
    public String registerAdmin(@RequestBody UserRegistrationDto request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Username already exists";
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }
        User user = new User();
        user.setUsername(request.getEmail());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setProfileImageUrl(request.getProfileImageUrl());
        if (request.getAddress() != null) {
            user.setAddress(request.getAddress());
        }
        else
        	user.setAddress("{}");
        user.setRoles(Collections.singleton(Role.ADMIN));
        userRepository.save(user);
        return "Admin registered successfully";
    }

    @PostMapping("/register-support")
    public String registerSupport(@RequestBody UserRegistrationDto request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Username already exists";
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }
        User user = new User();
        user.setUsername(request.getEmail());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setProfileImageUrl(request.getProfileImageUrl());
        if (request.getAddress() != null) {
            user.setAddress(request.getAddress());
        }
        else
        	user.setAddress("{}");
        user.setRoles(Collections.singleton(Role.SUPPORT));
        userRepository.save(user);
        return "Support registered successfully";
    }

    @GetMapping("/banners")
    public List<String> getAllBanners() {
        List<BannerImage> banners = adminReportService.getAllBanners();
        // Return as base64 strings for UI display
        return banners.stream()
                .map(b -> "data:" + b.getContentType() + ";base64," + java.util.Base64.getEncoder().encodeToString(b.getData()))
                .collect(Collectors.toList());
    }

    @GetMapping("/banners/{id}")
    public ResponseEntity<byte[]> getBannerById(@PathVariable UUID id) {
        BannerImage banner = adminReportService.getAllBanners().stream()
                .filter(b -> b.getId().equals(id)).findFirst().orElse(null);
        if (banner == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + banner.getFileName())
                .contentType(MediaType.parseMediaType(banner.getContentType()))
                .body(banner.getData());
    }
}
