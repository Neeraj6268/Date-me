package com.myapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "location")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String currLatitude;
    private String currLongitude;
    // @OneToOne(mappedBy = "location")
    // private User user;
}
