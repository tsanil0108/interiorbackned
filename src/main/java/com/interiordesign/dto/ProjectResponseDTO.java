// com.interiordesign.dto.ProjectResponseDTO.java
package com.interiordesign.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectResponseDTO {
    private Long id;
    private String title;
    private String category;
    private String imageUrl;
    private String description;
    private String images;  // ✅ This field stores comma-separated URLs
    private LocalDateTime createdAt;

    // ✅ Helper method to get images as list
    public List<String> getImageList() {
        if (images == null || images.isEmpty()) {
            return Arrays.asList(imageUrl);
        }
        return Arrays.asList(images.split(","));
    }
}