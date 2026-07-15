package com.compressor.image.Controller;

import com.compressor.image.DTO.UploadResponse;
import com.compressor.image.Service.ImageService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@AllArgsConstructor
@RequestMapping("/api/image")
public class ImageController {

    private final ImageService imageService;

    @PostMapping()
    public ResponseEntity<?> uploadImage(){
        try{
            UploadResponse uploadResponse = imageService.uploadImage();
            return ResponseEntity.ok(uploadResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
