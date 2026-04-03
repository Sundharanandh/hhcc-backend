package com.cg.genai.hhccapplication.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.genai.hhccapplication.entity.BannerImage;

public interface BannerImageRepository extends JpaRepository<BannerImage, UUID> {
}
