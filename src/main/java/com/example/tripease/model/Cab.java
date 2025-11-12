package com.example.tripease.model;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Cab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cabId;
    private boolean available;

    @Column(unique = true,nullable = true)
    private String cabNumber;

    @Column(nullable = false)
    private String cabModel;
    private int perKmRate;
}
