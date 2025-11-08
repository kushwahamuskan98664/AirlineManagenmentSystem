package com.muskan.AirlineReservationSystem.DTO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class PassengerDTO {
	
	private int PassengerID;
	
	private String FirstName;
	private String LastName;
	private String Email;
	private String PassportNumber;

	private int passengerID;
	public PassengerDTO() {
		super();
	}
	public PassengerDTO( String firstName, String lastName, String email, String passportNumber) {
		super();
		FirstName = firstName;
		LastName = lastName;
		Email = email;
		PassportNumber = passportNumber;
	}
	
	public int getPassengerID() {
	    return passengerID;
	}

	public void setPassengerId(int passengerId) {
	    this.passengerID = passengerId;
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
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getPassportNumber() {
		return PassportNumber;
	}
	public void setPassportNumber(String passportNumber) {
		PassportNumber = passportNumber;
	}
	
	
	

}
