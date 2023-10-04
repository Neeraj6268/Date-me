package com.myapp.impl;

import com.myapp.dao.ImageDao;
import com.myapp.entity.Image;
import com.myapp.exception.ImageException;
import com.myapp.repositry.ImageRepositry;
import com.myapp.utility.ImageUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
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
        pImage.setImage(ImageUtility.compressImage(file.getBytes()));
        return imageRepositry.save(pImage);
    }

    @Override
    public byte[] downloadImage(String fileName) {
        Optional<Image> imageData = imageRepositry.findByName(fileName);
        return ImageUtility.decompressImage(imageData.get().getImage());
    }

    @Override
    public List<byte[]> getAllImage() throws ImageException {
        List<Image> foundImages=imageRepositry.findAll();
        List<byte[]> images=new ArrayList<>();
        for(Image image:foundImages){
            images.add(image.getImage());
        }

        return images;
    }
}
