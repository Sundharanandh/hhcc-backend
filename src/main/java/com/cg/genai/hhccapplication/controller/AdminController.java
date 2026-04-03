package com.cg.genai.hhccapplication.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.cg.genai.hhccapplication.dto.PaymentDto;
import com.cg.genai.hhccapplication.dto.UserRegistrationDto;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.service.AdminReportService;
import com.cg.genai.hhccapplication.service.PaymentService;
import com.cg.genai.hhccapplication.service.UserService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    @Autowired
    private AdminReportService adminReportService;
    @Autowired
    private UserService userService;
    @Autowired
    private PaymentService paymentService;

    

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserRegistrationDto>> getUserReports() {
		List<UserRegistrationDto> users = userService.getAllUsers();
		if (users.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(users);
	}
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserRegistrationDto> getUserDetails(@PathVariable UUID userId) {
    	UserRegistrationDto userRegistrationDto=userService.findByUserId(userId);
		return userRegistrationDto != null ? ResponseEntity.ok(userRegistrationDto) : ResponseEntity.notFound().build();
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/user-edit/{userId}")
    public ResponseEntity<UserRegistrationDto> editUserDetails(@PathVariable UUID userId,@RequestBody UserRegistrationDto userRegistrationDto) {
    	userRegistrationDto=adminReportService.updateUserData(userId,userRegistrationDto);
       		if (userRegistrationDto != null) {
			return ResponseEntity.ok(userRegistrationDto);
		} else {
			return ResponseEntity.notFound().build();
		}
    }
    @DeleteMapping("/user-delete/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteUser(@PathVariable UUID userId) {
		try {
			userService.deleteUser(userId);
			return ResponseEntity.ok("User deleted successfully");
		} catch (Exception e) {
			return ResponseEntity.badRequest().body("Failed to delete user: " + e.getMessage());
		}
	}
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/payments")
    public ResponseEntity<List<PaymentDto>> getPaymentsByUserId() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }
   
    @PostMapping(value = "/banner/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> uploadBanners(@RequestParam("files") List<MultipartFile> files) {
        try {
        	adminReportService.saveBanners(files);
            return ResponseEntity.ok("Banners uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to upload banners: " + e.getMessage());
        }
    }
    
    
}
