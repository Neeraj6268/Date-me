package com.myapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String email;
    private String name;
    private String gender;
    private String password;
    private String status;
    private String fbProfileUrl;
    private String instaProfileUrl;
    private boolean isActiveUser;
    private boolean isPaidUser;
    @Lob
    @Column(name = "profilePhoto",columnDefinition = "LONGBLOB")
    private byte[] profilePhoto;
    private double currLatitude;
    private double currLongitude;
}
