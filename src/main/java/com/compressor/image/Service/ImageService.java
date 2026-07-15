package com.compressor.image.Service;


import com.compressor.image.DTO.UploadResponse;
import com.compressor.image.Enitity.ImageMetaData;
import com.compressor.image.Repo.ImageRepo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;

import java.time.Duration;

@Service
@AllArgsConstructor
public class ImageService {

    private final ImageRepo imageRepo;
    private final S3Presigner s3Presigner;

    @Value("${aws.bucket}")
    private String bucket;

    public UploadResponse uploadImage() {

        ImageMetaData metaData = new ImageMetaData();
        metaData.setOrgImageKey(metaData.getImageId().toString());
        metaData.setCompImageKey(metaData.getImageId().toString());
        String key = metaData.getOrgImageKey();

        PutObjectRequest objectRequest = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType("image/jpeg")
                .build();

        PresignedPutObjectRequest presignedPutObjectRequest = s3Presigner.presignPutObject(
                p -> p.putObjectRequest(objectRequest).signatureDuration(Duration.ofMinutes(5)));

        imageRepo.save(metaData);

        return new UploadResponse(metaData.getOrgImageKey(),presignedPutObjectRequest.url().toString());
    }
}
