package com.example.tripease.service;

import com.example.tripease.dto.request.DriverRequest;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.dto.response.DriverResponse;
import com.example.tripease.exception.DriverNotFoundException;
import com.example.tripease.model.Customer;
import com.example.tripease.model.Driver;
import com.example.tripease.repository.DriverRepository;
import com.example.tripease.transformer.CustomerTransformer;
import com.example.tripease.transformer.DriverTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    @Autowired
    DriverRepository driverRepository;

    public DriverResponse addDriver(DriverRequest driverRequest) {

        // RequestDTO -> Entity
        Driver driver = DriverTransformer.driverRequestToDriver(driverRequest);

        // save the entity to DB
        Driver savedDriver = driverRepository.save(driver);

        // Saved Entity -> ResponseDTO
        return DriverTransformer.driverToDriverResponse(driver);
    }

    public List<DriverResponse> getAllByName(String name) {

        List<Driver> drivers = driverRepository.findByName(name);

        List<DriverResponse> driverResponses = new ArrayList<>();
        for(Driver driver: drivers){
            driverResponses.add(DriverTransformer.driverToDriverResponse(driver));
        }

        if(driverResponses.isEmpty()){
            throw new DriverNotFoundException("Invalid driver name.");
        }

        return driverResponses;

    }
}
