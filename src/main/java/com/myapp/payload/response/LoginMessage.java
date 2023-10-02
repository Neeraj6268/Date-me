package com.myapp.payload.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class LoginMessage {
    private Long id;
    private String message;
    private String name;
    private String email;
    private String fbProfileUrl;
    private String instaProfileUrl;
    private boolean isPaidUser;
    private byte[] profilePhoto;
    private String gender;
}
