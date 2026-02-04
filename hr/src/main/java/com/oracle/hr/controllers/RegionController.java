package com.oracle.hr.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import com.oracle.hr.entities.RegionEntity;
import com.oracle.hr.repositories.RegionRepository;

@RestController
@RequestMapping("api/regions")
public class RegionController {

    private final RegionRepository regionRepository;

    public RegionController(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    @GetMapping("/")
    public List<RegionEntity> getAllRegion(){
        return regionRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegionEntity> getRegionById(@PathVariable int id){
        Optional<RegionEntity> regionOptional = regionRepository.findById(id);
        return regionOptional.map(ResponseEntity::ok)
                            .orElseGet(() -> ResponseEntity.notFound().build());
    }


}
