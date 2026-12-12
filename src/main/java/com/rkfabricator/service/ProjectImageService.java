
package com.rkfabricator.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProjectImageService {

    private final Path uploadDir =
            Paths.get("uploads", "projects").toAbsolutePath().normalize();

    public List<String> saveImages(MultipartFile[] images) throws IOException {

        List<String> imagePaths = new ArrayList<>();

        if (images == null || images.length == 0) {
            return imagePaths;
        }

        Files.createDirectories(uploadDir);

        for (MultipartFile image : images) {

            if (image == null || image.isEmpty()) {
                continue;
            }

            String originalName = image.getOriginalFilename();

            if (originalName == null || !originalName.contains(".")) {
                throw new IllegalArgumentException("Invalid image file");
            }

            String extension = originalName
                    .substring(originalName.lastIndexOf("."))
                    .toLowerCase();

            if (!List.of(".jpg", ".jpeg", ".png", ".webp")
                    .contains(extension)) {
                throw new IllegalArgumentException("Only JPG, PNG and WEBP images allowed");
            }

            String fileName = UUID.randomUUID() + extension;

            Path targetPath = uploadDir.resolve(fileName).normalize();

            if (!targetPath.startsWith(uploadDir)) {
                throw new IllegalArgumentException("Invalid file path");
            }

            Files.copy(image.getInputStream(), targetPath);

            imagePaths.add("/uploads/projects/" + fileName);
        }

        return imagePaths;
    }
}
