package com.oracle.hr.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oracle.hr.entities.LocationEntity;
import com.oracle.hr.repositories.LocationRepository;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/locations")
public class LocationController {

    private final LocationRepository locationRepository;

    public LocationController(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @GetMapping
    public List<LocationEntity> getAllLocations(){ 
        return locationRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationEntity> getLocationById(@PathVariable int id){ 
        Optional<LocationEntity> locationOptional = locationRepository.findById(id);
        return locationOptional.map(ResponseEntity::ok)
                                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
