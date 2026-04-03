package com.cg.genai.hhccapplication.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cg.genai.hhccapplication.dto.UserDto;
import com.cg.genai.hhccapplication.dto.UserRegistrationDto;
import com.cg.genai.hhccapplication.entity.BannerImage;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.BannerImageRepository;
import com.cg.genai.hhccapplication.repository.UserRepository;

@Service
public class AdminReportService {
    
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private BannerImageRepository bannerImageRepository;

   
    public List<UserDto> getUserReports(String username) {
		return userRepository.findAll().stream()
				.filter(user -> !user.getUsername().equals(username))
				.map(user -> new UserDto(user.getId(), user.getUsername(), user.getRoles()))
				.toList();
	}
    
    public void saveBanners(List<MultipartFile> files) throws IOException {
        for (MultipartFile file : files) {
            BannerImage banner = new BannerImage();
            banner.setFileName(file.getOriginalFilename());
            banner.setData(file.getBytes());
            banner.setContentType(file.getContentType());
            banner.setUploadedAt(LocalDateTime.now());
            bannerImageRepository.save(banner);
        }
    }

    public List<BannerImage> getAllBanners() {
        return bannerImageRepository.findAll();
    }
    public UserRegistrationDto updateUserData(UUID userId,UserRegistrationDto userRegistrationDto) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
		user.setFirstName(userRegistrationDto.getFirstName());
		user.setLastName(userRegistrationDto.getLastName());
		user.setPhone(userRegistrationDto.getPhone());
		user.setDateOfBirth(userRegistrationDto.getDateOfBirth());
		user.setAddress(userRegistrationDto.getAddress());
		user.setCreatedAt(LocalDateTime.now());
		userRepository.save(user);
		return userRegistrationDto;
	}
}
