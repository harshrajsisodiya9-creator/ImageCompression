package com.compressor.image.Repo;


import com.compressor.image.Enitity.ImageMetaData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ImageRepo extends JpaRepository<ImageMetaData, UUID> {

}
