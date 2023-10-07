package com.myapp.payload.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CurrentUserResponse {
    private Long id;
    private String name;
    private String email;
    private byte[] profilePhoto;
    private String gender;
    private String currLatitude;
    private String currLongitude;
    private String fbProfileUrl;
    private String instaProfileUrl;
    private boolean isActiveUser;
    private boolean isPaidUser;
}
