package com.oracle.hr.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "REGIONS")
public class RegionEntity {

    @Id
    @Column(name = "REGION_ID")
    private int regionId;

    @Column(name = "REGION_NAME", length = 25)
    private String regionName;

    public RegionEntity() {
    }

    public RegionEntity(int regionId, String regionName) {
        this.regionId = regionId;
        this.regionName = regionName;
    }

    public int getRegionId() {
        return regionId;
    }

    public void setRegionId(int regionId) {
        this.regionId = regionId;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    
}
