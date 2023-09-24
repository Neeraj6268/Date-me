package com.myapp.impl;

import com.myapp.dao.ImageDao;
import com.myapp.entity.Image;
import com.myapp.repositry.ImageRepositry;
import com.myapp.util.ImageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class ImageDaoImpl implements ImageDao {
    @Autowired
    private ImageRepositry imageRepositry;
    @Override
    public Image uploadImage(MultipartFile file) throws IOException {
        Image pImage = new Image();
        pImage.setName(file.getOriginalFilename());
        pImage.setType(file.getContentType());
        pImage.setImage(ImageUtil.compressImage(file.getBytes()));
        return imageRepositry.save(pImage);
    }

    @Override
    public byte[] downloadImage(String fileName) {
        Optional<Image> imageData = imageRepositry.findByName(fileName);
        return ImageUtil.decompressImage(imageData.get().getImage());
    }
}
