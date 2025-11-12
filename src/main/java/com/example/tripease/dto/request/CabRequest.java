package com.example.tripease.dto.request;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CabRequest {

    @Column(unique = true,nullable = true)
    private String cabNumber;

    @Column(nullable = false)
    private String cabModel;

    private int perKmRate;
}
