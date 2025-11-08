package com.muskan.AirlineReservationSystem.model
;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int airportId;

    private String airportCode;
    private String airportName;
    private String location;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "airport_facilities",
        joinColumns = @JoinColumn(name = "airport_id")
    )
    @Column(name = "facilities")
    private List<String> facilities;

    // getters and setters
    public int getAirportId() {
        return airportId;
    }

    public void setAirportId(int airportId) {
        this.airportId = airportId;
    }

    public String getAirportCode() {
        return airportCode;
    }

    public void setAirportCode(String airportCode) {
        this.airportCode = airportCode;
    }

    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        this.airportName = airportName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<String> getFacilities() {
        return facilities;
    }

    public void setFacilities(List<String> facilities) {
        this.facilities = facilities;
    }
}
