package com.compressor.image.DTO;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class UploadResponse {

    private String imageName;
    private String url;
}
