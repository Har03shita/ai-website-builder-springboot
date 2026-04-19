package com.example.ai_website_builder.service;

import com.example.ai_website_builder.dto.WebsiteRequest;
import com.example.ai_website_builder.entity.Website;
import com.example.ai_website_builder.repository.WebsiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class WebsiteService {

    @Autowired
    private WebsiteRepository websiteRepository;

    // Generate + Save + 5/day limit
    public Website generateWebsite(WebsiteRequest request) {

        long count = websiteRepository.countByUserIdAndCreatedDate(
                request.getUserId(),
                LocalDate.now()
        );

        if (count >= 5) {
            return null;
        }

        Website website = new Website();

        // User input
        website.setBusinessName(request.getBusinessName());
        website.setBusinessType(request.getBusinessType());
        website.setDescription(request.getDescription());
        website.setUserId(request.getUserId());
        website.setCreatedDate(LocalDate.now());

        // Mock AI generated content
        website.setWebsiteTitle(request.getBusinessName() + " Official Website");
        website.setTagline("Best " + request.getBusinessType() + " Services For You");

        website.setAboutSection(
                request.getBusinessName() +
                        " is a trusted " +
                        request.getBusinessType() +
                        " business dedicated to customer satisfaction."
        );

        website.setServices("Consulting, Support, Premium Service");

        return websiteRepository.save(website);
    }

    // Get all with pagination
    public Page<Website> getAllWebsites(int page, int size) {
        return websiteRepository.findAll(PageRequest.of(page, size));
    }

    // Get by id
    public Website getWebsiteById(Long id) {
        return websiteRepository.findById(id).orElse(null);
    }

    // Update
    public Website updateWebsite(Long id, WebsiteRequest request) {

        Website website = websiteRepository.findById(id).orElse(null);

        if (website == null) {
            return null;
        }

        website.setBusinessName(request.getBusinessName());
        website.setBusinessType(request.getBusinessType());
        website.setDescription(request.getDescription());

        return websiteRepository.save(website);
    }

    // Delete
    public String deleteWebsite(Long id) {

        if (!websiteRepository.existsById(id)) {
            return "Website not found";
        }

        websiteRepository.deleteById(id);

        return "Website deleted successfully";
    }
}