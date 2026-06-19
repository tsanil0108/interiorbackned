// com.interiordesign.service.ReviewService.java
package com.interiordesign.service;

import com.interiordesign.dto.ReviewRequestDTO;
import com.interiordesign.dto.ReviewResponseDTO;
import com.interiordesign.entity.Review;
import com.interiordesign.exception.ResourceNotFoundException;
import com.interiordesign.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    @Transactional
    public ReviewResponseDTO addReview(ReviewRequestDTO dto) {
        Review review = Review.builder()
                .name(dto.getName())
                .role(dto.getRole())
                .quote(dto.getQuote())
                .rating(dto.getRating())
                .project(dto.getProject())
                .image(dto.getImage())
                .isApproved(false) // Pending approval
                .build();

        Review saved = reviewRepository.save(review);
        return mapToResponseDTO(saved);
    }

    @Transactional
    public ReviewResponseDTO approveReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + id));
        review.setIsApproved(true);
        Review updated = reviewRepository.save(review);
        return mapToResponseDTO(updated);
    }

    @Transactional
    public void deleteReview(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new ResourceNotFoundException("Review not found with id: " + id);
        }
        reviewRepository.deleteById(id);
    }

    public List<ReviewResponseDTO> getApprovedReviews() {
        return reviewRepository.findByIsApprovedTrueOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public List<ReviewResponseDTO> getAllReviews() {
        return reviewRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public long getApprovedCount() {
        return reviewRepository.countByIsApprovedTrue();
    }

    private ReviewResponseDTO mapToResponseDTO(Review review) {
        return ReviewResponseDTO.builder()
                .id(review.getId())
                .name(review.getName())
                .role(review.getRole())
                .quote(review.getQuote())
                .rating(review.getRating())
                .project(review.getProject())
                .image(review.getImage())
                .isApproved(review.getIsApproved())
                .createdAt(review.getCreatedAt())
                .build();
    }
}