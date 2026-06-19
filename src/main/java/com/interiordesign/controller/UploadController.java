// com.interiordesign.controller.UploadController.java
package com.interiordesign.controller;

import com.interiordesign.dto.ApiResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
public class UploadController {

    @Value("${app.upload.dir:./uploads/projects/}")
    private String uploadDir;

    @PostMapping("/images")
    public ResponseEntity<ApiResponseDTO<List<String>>> uploadImages(
            @RequestParam("files") List<MultipartFile> files) {

        List<String> uploadedUrls = new ArrayList<>();

        try {
            // Create upload directory if not exists
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            for (MultipartFile file : files) {
                if (file.isEmpty()) continue;

                // Generate unique filename
                String originalFileName = file.getOriginalFilename();
                String extension = originalFileName.substring(originalFileName.lastIndexOf("."));
                String fileName = UUID.randomUUID().toString() + extension;

                // Save file
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(file.getInputStream(), filePath);

                // ✅ Return full URL with localhost
                String fileUrl = "http://localhost:8080/api/uploads/" + fileName;
                uploadedUrls.add(fileUrl);
            }

            return ResponseEntity.ok(
                    ApiResponseDTO.success("Images uploaded successfully", uploadedUrls)
            );

        } catch (IOException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDTO.error("Failed to upload images: " + e.getMessage()));
        }
    }
}