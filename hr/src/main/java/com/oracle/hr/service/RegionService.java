package com.oracle.hr.service;

import java.util.List;

import javax.swing.plaf.synth.Region;

import org.springframework.stereotype.Service;

import com.oracle.hr.entities.RegionEntity;
import com.oracle.hr.exception.ResourceNotFoundException;
import com.oracle.hr.repositories.RegionRepository;

@Service
public class RegionService {

    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }
    
    public List<RegionEntity> findAll() {
        return regionRepository.findAll();
    }

    public RegionEntity findById(Integer id) {
        return regionRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Region", "id", id));
    }
}
