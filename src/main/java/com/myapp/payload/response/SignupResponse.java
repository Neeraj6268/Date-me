package com.myapp.payload.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SignupResponse {
    private String message;
    private boolean status;
}
