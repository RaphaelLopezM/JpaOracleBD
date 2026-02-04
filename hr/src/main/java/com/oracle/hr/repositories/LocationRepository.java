package com.oracle.hr.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oracle.hr.entities.LocationEntity;

public interface LocationRepository extends JpaRepository<LocationEntity, Integer>{

}
