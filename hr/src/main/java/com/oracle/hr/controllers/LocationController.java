package com.oracle.hr.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oracle.hr.entities.LocationEntity;
import com.oracle.hr.repositories.LocationRepository;
import com.oracle.hr.service.LocationService;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping
    public List<LocationEntity> getAllLocations(){ 
        return locationService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationEntity> getLocationById(@PathVariable int id){ 
        LocationEntity locationEntity = locationService.findLocationById(id);
        return ResponseEntity.ok(locationEntity);
    }
}
