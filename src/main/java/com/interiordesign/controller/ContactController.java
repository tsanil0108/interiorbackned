package com.interiordesign.controller;


import com.interiordesign.dto.ApiResponseDTO;
import com.interiordesign.dto.ContactRequestDTO;
import com.interiordesign.dto.ContactResponseDTO;
import com.interiordesign.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    // Public: submit inquiry from Contact Us page
    @PostMapping
    public ResponseEntity<ApiResponseDTO<ContactResponseDTO>> saveInquiry(
            @Valid @RequestBody ContactRequestDTO dto) {
        ContactResponseDTO saved = contactService.saveInquiry(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success("Inquiry submitted successfully", saved));
    }

    // Admin only: view all leads
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<ContactResponseDTO>>> getAllInquiries() {
        List<ContactResponseDTO> inquiries = contactService.getAllInquiries();
        return ResponseEntity.ok(ApiResponseDTO.success("Inquiries fetched successfully", inquiries));
    }

    // Admin only: view single lead
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<ContactResponseDTO>> getInquiryById(@PathVariable Long id) {
        ContactResponseDTO inquiry = contactService.getInquiryById(id);
        return ResponseEntity.ok(ApiResponseDTO.success("Inquiry fetched successfully", inquiry));
    }

    // Admin only: delete a lead
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Object>> deleteInquiry(@PathVariable Long id) {
        contactService.deleteInquiry(id);
        return ResponseEntity.ok(ApiResponseDTO.success("Inquiry deleted successfully", null));
    }
}