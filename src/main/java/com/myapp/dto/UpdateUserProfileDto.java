package com.myapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
public class UpdateUserProfileDto {
    private String email;
    private String name;
    private String gender;
    private String fbProfileUrl;
    private String instaProfileUrl;
    private MultipartFile profilePhoto;
}
