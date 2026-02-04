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
import com.oracle.hr.service.RegionService;

@RestController
@RequestMapping("api/regions")
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    @GetMapping("/")
    public List<RegionEntity> getAllRegion(){
        return regionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegionEntity> getRegionById(@PathVariable int id){
        RegionEntity regionEntity = regionService.findById(id);
        return ResponseEntity.ok(regionEntity);
    }


}
