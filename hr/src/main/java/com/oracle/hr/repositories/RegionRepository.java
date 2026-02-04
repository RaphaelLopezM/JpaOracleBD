package com.oracle.hr.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oracle.hr.entities.RegionEntity;

public interface RegionRepository extends JpaRepository<RegionEntity, Integer> {

}
