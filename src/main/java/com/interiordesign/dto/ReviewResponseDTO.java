// com.interiordesign.dto.ReviewResponseDTO.java
package com.interiordesign.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponseDTO {
    private Long id;
    private String name;
    private String role;
    private String quote;
    private Integer rating;
    private String project;
    private String image;
    private Boolean isApproved;
    private LocalDateTime createdAt;
}