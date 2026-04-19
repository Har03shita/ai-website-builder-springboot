package com.example.ai_website_builder.controller;

import com.example.ai_website_builder.dto.ApiResponse;
import com.example.ai_website_builder.dto.WebsiteRequest;
import com.example.ai_website_builder.entity.Website;
import com.example.ai_website_builder.service.WebsiteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/website")
public class WebsiteController {

    @Autowired
    private WebsiteService websiteService;


    @PostMapping("/generate")
    public ApiResponse generate(@Valid @RequestBody WebsiteRequest request) {

        Website website = websiteService.generateWebsite(request);

        if (website == null) {
            return new ApiResponse(false, "Daily limit reached (5/day)", null);
        }

        return new ApiResponse(true, "Website generated successfully", website);
    }

    // Get all websites with pagination
    @GetMapping("/all")
    public ApiResponse getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<Website> websites = websiteService.getAllWebsites(page, size);

        return new ApiResponse(true, "Websites fetched successfully", websites);
    }

    // Get by id
    @GetMapping("/{id}")
    public ApiResponse getById(@PathVariable Long id) {

        Website website = websiteService.getWebsiteById(id);

        if (website == null) {
            return new ApiResponse(false, "Website not found", null);
        }

        return new ApiResponse(true, "Website found", website);
    }

    // Update
    @PutMapping("/update/{id}")
    public ApiResponse update(
            @PathVariable Long id,
            @Valid @RequestBody WebsiteRequest request) {

        Website website = websiteService.updateWebsite(id, request);

        if (website == null) {
            return new ApiResponse(false, "Website not found", null);
        }

        return new ApiResponse(true, "Website updated successfully", website);
    }

    // Delete
    @DeleteMapping("/delete/{id}")
    public ApiResponse delete(@PathVariable Long id) {

        String message = websiteService.deleteWebsite(id);

        if (message.equals("Website not found")) {
            return new ApiResponse(false, message, null);
        }

        return new ApiResponse(true, message, null);
    }
}