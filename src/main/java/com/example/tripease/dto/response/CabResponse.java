package com.example.tripease.dto.response;

import jakarta.persistence.Column;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class CabResponse {

    private boolean available;

    @Column(unique = true,nullable = true)
    private String cabNumber;

    @Column(nullable = false)
    private String cabModel;
    private int perKmRate;

    private DriverResponse driver;
}
