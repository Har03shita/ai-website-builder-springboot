package com.example.ai_website_builder.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "websites")
@Data
public class Website {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String businessName;
    private String businessType;

    @Column(length = 1000)
    private String description;

    private String websiteTitle;
    private String tagline;

    @Column(length = 2000)
    private String aboutSection;

    @Column(length = 1000)
    private String services;

    private Long userId;

    private LocalDate createdDate;
}