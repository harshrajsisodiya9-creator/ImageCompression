package com.compressor.image.Enitity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ImageMetaData {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID imageId;

    private String orgImageKey;

    private String compImageKey;
}
