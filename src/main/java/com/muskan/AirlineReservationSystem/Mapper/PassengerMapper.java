package com.muskan.AirlineReservationSystem.Mapper;

import com.muskan.AirlineReservationSystem.DTO.BookingDTO;
import com.muskan.AirlineReservationSystem.DTO.PassengerDTO;
import com.muskan.AirlineReservationSystem.model.Booking;
import com.muskan.AirlineReservationSystem.model.Flight;
import com.muskan.AirlineReservationSystem.model.Passenger;

public class PassengerMapper {
	
	
	// PassengerEntity to passerngerDTO
	public static PassengerDTO toDTO(Passenger passenger) {
		PassengerDTO dto = new PassengerDTO();
		
		dto.setPassengerId(passenger.getPassengerID());
		dto.setFirstName(passenger.getFirstName());
		dto.setLastName(passenger.getLastName());
		dto.setEmail(passenger.getEmail());
		dto.setPassportNumber(passenger.getPassportNumber());
		
		return dto;
	}
	
	// PassengerDTO to PassengerEntity
	public static Passenger toEntity(PassengerDTO dto) {
		Passenger passenger = new Passenger();
	
		 passenger.setPassengerID(dto.getPassengerID());
		 passenger.setFirstName(dto.getFirstName());
		 passenger.setLastName(dto.getLastName());
		 passenger.setEmail(dto.getEmail());
		 passenger.setPassportNumber(dto.getPassportNumber());
		 
		 return passenger;
	
	}
	
	
	
	

}
