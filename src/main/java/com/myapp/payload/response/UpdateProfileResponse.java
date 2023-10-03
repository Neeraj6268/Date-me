package com.myapp.payload.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProfileResponse {
    private String message;
    private String name;
    private String email;
    private String fbProfileUrl;
    private String instaProfileUrl;
    private byte[] profilePhoto;
    private String gender;
}
