package com.example.ai_website_builder.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class WebsiteRequest {

    @NotBlank(message = "Business Name is required")
//    @Size(min = 3, message = "Minimum 3 characters required")
    private String businessName;

    @NotBlank(message = "Business Type is required")
    private String businessType;

    @NotBlank(message = "Description is required")
    private String description;

    private Long userId;
}