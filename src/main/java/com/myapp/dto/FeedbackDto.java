package com.myapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class FeedbackDto {
    private Long id;
    private String name;
    private String email;
    private String feedbackMessage;
}
