package com.oracle.hr.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "COUNTRIES")
public class CountryEntity {

    @Id
    @Column(name = "COUNTRY_ID", length = 2, columnDefinition = "CHAR(2)")
    private String countryId;

    @Column(name = "COUNTRY_NAME", length = 40)
    private String countryName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "REGION_ID")
    private RegionEntity region;

    /*@OneToMany
    private List<LocationEntity> locationEntities = new ArrayList<>();*/

    public CountryEntity() {
    }

    public CountryEntity(String countryId, String countryName, RegionEntity region) {
        this.countryId = countryId;
        this.countryName = countryName;
        this.region = region;
    }

    public String getCountryId() {
        return countryId;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public RegionEntity getRegion() {
        return region;
    }

    public void setRegionId(RegionEntity region) {
        this.region = region;
    }

    

}
