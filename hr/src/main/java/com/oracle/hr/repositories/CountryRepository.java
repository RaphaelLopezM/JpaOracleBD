package com.oracle.hr.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oracle.hr.entities.CountryEntity;

public interface CountryRepository extends JpaRepository<CountryEntity, String>{

}
