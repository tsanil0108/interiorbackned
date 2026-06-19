// com.interiordesign.controller.ReviewController.java
package com.interiordesign.controller;

import com.interiordesign.dto.ApiResponseDTO;
import com.interiordesign.dto.ReviewRequestDTO;
import com.interiordesign.dto.ReviewResponseDTO;
import com.interiordesign.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // Public: Submit a review
    @PostMapping
    public ResponseEntity<ApiResponseDTO<ReviewResponseDTO>> addReview(
            @Valid @RequestBody ReviewRequestDTO dto) {
        ReviewResponseDTO saved = reviewService.addReview(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDTO.success("Review submitted for approval", saved));
    }

    // Public: Get approved reviews only
    @GetMapping
    public ResponseEntity<ApiResponseDTO<List<ReviewResponseDTO>>> getApprovedReviews() {
        List<ReviewResponseDTO> reviews = reviewService.getApprovedReviews();
        return ResponseEntity.ok(ApiResponseDTO.success("Reviews fetched successfully", reviews));
    }

    // Admin only: Get all reviews (including pending)
    @GetMapping("/all")
    public ResponseEntity<ApiResponseDTO<List<ReviewResponseDTO>>> getAllReviews() {
        List<ReviewResponseDTO> reviews = reviewService.getAllReviews();
        return ResponseEntity.ok(ApiResponseDTO.success("All reviews fetched successfully", reviews));
    }

    // Admin only: Approve a review
    @PutMapping("/{id}/approve")
    public ResponseEntity<ApiResponseDTO<ReviewResponseDTO>> approveReview(@PathVariable Long id) {
        ReviewResponseDTO approved = reviewService.approveReview(id);
        return ResponseEntity.ok(ApiResponseDTO.success("Review approved successfully", approved));
    }

    // Admin only: Delete a review
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<Object>> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.ok(ApiResponseDTO.success("Review deleted successfully", null));
    }

    // Public: Get approved review count
    @GetMapping("/count")
    public ResponseEntity<ApiResponseDTO<Long>> getApprovedCount() {
        long count = reviewService.getApprovedCount();
        return ResponseEntity.ok(ApiResponseDTO.success("Review count fetched", count));
    }
}