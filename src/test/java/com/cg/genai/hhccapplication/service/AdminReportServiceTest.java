package com.cg.genai.hhccapplication.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.multipart.MultipartFile;

import com.cg.genai.hhccapplication.dto.UserDto;
import com.cg.genai.hhccapplication.entity.BannerImage;
import com.cg.genai.hhccapplication.entity.User;
import com.cg.genai.hhccapplication.repository.BannerImageRepository;
import com.cg.genai.hhccapplication.repository.UserRepository;

class AdminReportServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private BannerImageRepository bannerImageRepository;
    @Mock
    private MultipartFile file;
    @InjectMocks
    private AdminReportService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getUserReports_success() {
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setUsername("admin");
        user.setRoles(java.util.Set.of(com.cg.genai.hhccapplication.entity.Role.ADMIN));
        when(userRepository.findAll()).thenReturn(List.of(user));
        List<UserDto> result = service.getUserReports("other");
        assertNotNull(result);
    }

    @Test
    void saveBanners_success() throws IOException {
        when(file.getOriginalFilename()).thenReturn("banner.jpg");
        when(file.getBytes()).thenReturn(new byte[]{1,2,3});
        when(file.getContentType()).thenReturn("image/jpeg");
        doReturn(new BannerImage()).when(bannerImageRepository).save(any(BannerImage.class));
        service.saveBanners(List.of(file));
        verify(bannerImageRepository, times(1)).save(any(BannerImage.class));
    }
}
