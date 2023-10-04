package com.myapp.dao;

import com.myapp.entity.Image;
import com.myapp.exception.ImageException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ImageDao {
    public Image uploadImage(MultipartFile file) throws IOException;
    public byte[] downloadImage(String fileName);
    public List<byte[]> getAllImage()throws ImageException;
}
