package com.muskan.AirlineReservationSystem.DTO;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


public class AirlineDTO {
	
	private int airlineID;
	private String airlineName;
	private String contactNumber;
	private String operationRegion;
	
	public int getAirlineID() {
		return airlineID;
	}
	
	public void setAirlineID(int airlineID) {
		this.airlineID = airlineID;
	}
	
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public String getOperationRegion() {
		return operationRegion;
	}
	public void setOperationRegion(String operationRegion) {
		this.operationRegion = operationRegion;
	}
	public AirlineDTO() {
		super();
		this.airlineName = airlineName;
		this.contactNumber = contactNumber;
		this.operationRegion = operationRegion;
	}
	
	
	}
