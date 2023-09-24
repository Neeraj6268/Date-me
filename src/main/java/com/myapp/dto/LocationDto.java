package com.myapp.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class LocationDto {
  private String email;
  private String currLatitude;
  private String currLongitude;   
}
