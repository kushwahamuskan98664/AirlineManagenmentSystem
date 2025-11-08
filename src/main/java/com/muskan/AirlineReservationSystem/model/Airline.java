package com.muskan.AirlineReservationSystem.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Airline {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int airlineID;
	private String airlineName;
	private String contactNumber;
	private String operationRegion;
	
	public Airline( ) {
		super();	
	}
	
	
	public Airline(int airlineID, String airlineName, String contactNumber, String operationRegion) {
		super();
		this.airlineID = airlineID;
		this.airlineName = airlineName;
		this.contactNumber = contactNumber;
		this.operationRegion = operationRegion;
	}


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

}
