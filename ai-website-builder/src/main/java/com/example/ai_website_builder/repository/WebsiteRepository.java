package com.example.ai_website_builder.repository;

import com.example.ai_website_builder.entity.Website;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface WebsiteRepository extends JpaRepository<Website, Long> {

    long countByUserIdAndCreatedDate(Long userId, LocalDate createdDate);
}