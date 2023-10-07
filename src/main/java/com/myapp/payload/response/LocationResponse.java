package com.myapp.payload.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocationResponse {
    private Long id;
    private String email;
    private String name;
    private String fbProfileUrl;
    private String instaProfileUrl;
    private String currLatitude;
    private String currLongitude;
    private String gender;
    private byte[] profilePhoto;
}
