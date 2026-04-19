package com.example.ai_website_builder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponse {

    private boolean status;
    private String message;
    private Object data;
}