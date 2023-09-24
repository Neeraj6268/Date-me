package com.myapp.dao;

import com.myapp.entity.Image;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ImageDao {
    public Image uploadImage(MultipartFile file) throws IOException;
    public byte[] downloadImage(String fileName);
}
