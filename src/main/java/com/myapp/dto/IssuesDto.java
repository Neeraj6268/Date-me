package com.myapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class IssuesDto {
    private Long id;
    private String name;
    private String email;
    private String issue;
}
