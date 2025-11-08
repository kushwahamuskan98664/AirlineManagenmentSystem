package com.muskan.AirlineReservationSystem.DTO;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


public class AirportDTO {
	private String airportCode;
	private String airportName;
	private String location;
	private List<String> facilities;
	
	public AirportDTO() {}
	
	public AirportDTO(String airportCode, String airportName, String location, List<String> facilities) {
		super();
		this.airportCode = airportCode;
		this.airportName = airportName;
		this.location = location;
		this.facilities = facilities;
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
