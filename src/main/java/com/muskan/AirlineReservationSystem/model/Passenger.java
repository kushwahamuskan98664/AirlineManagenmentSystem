package com.muskan.AirlineReservationSystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Passenger {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int passengerID;
	private String FirstName;
	private String LastName;
	private String email;
	
	
	private String passportNumber;
	public Passenger() {
		super();
	}
	public Passenger(int passengerID, String firstName, String lastName, String email, String passportNumber) {
		super();
		passengerID = passengerID;
		FirstName = firstName;
		LastName = lastName;
		email = email;
		passportNumber = passportNumber;
	}
	public int getPassengerID() {
		return passengerID;
	}
	public void setPassengerID(int passengerID) {
		passengerID = passengerID;
	}
	public String getFirstName() {
		return FirstName;
	}
	public void setFirstName(String firstName) {
		FirstName = firstName;
	}
	public String getLastName() {
		return LastName;
	}
	public void setLastName(String lastName) {
		LastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		email = email;
	}
	public String getPassportNumber() {
		return passportNumber;
	}
	public void setPassportNumber(String passportNumber) {
		passportNumber = passportNumber;
	}
	

}
