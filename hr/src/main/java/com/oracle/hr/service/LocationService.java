package com.oracle.hr.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.oracle.hr.entities.LocationEntity;
import com.oracle.hr.exception.ResourceNotFoundException;
import com.oracle.hr.repositories.LocationRepository;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public List<LocationEntity> findAll(){
        return locationRepository.findAll();
    }

    public LocationEntity findLocationById(Integer id){
        return locationRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Location", "id", id));        
    }
}
