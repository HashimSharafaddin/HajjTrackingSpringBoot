package com.hash.hajjtracking.service.user;

import com.hash.hajjtracking.model.UserImages;
import com.hash.hajjtracking.repository.ImageRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
public class ImageService {

    @Value("${image.upload.dir}")
    private String uploadDir;

    private final ImageRepository imageRepository;

    public ImageService(ImageRepository imageRepository) {
        this.imageRepository = imageRepository;
    }

    public String uploadImage(MultipartFile file) throws IOException {
        // Generate a unique name for the file
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        // Save the file to the upload directory
        File destinationFile = new File(uploadDir, fileName);
        file.transferTo(destinationFile);

        // Save the file name in the database
        UserImages image = new UserImages();
        image.setImageFileName(fileName);
        imageRepository.save(image);

        return fileName;
    }
}
