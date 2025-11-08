package com.muskan.AirlineReservationSystem.Mapper;

import com.muskan.AirlineReservationSystem.DTO.AirlineDTO;
import com.muskan.AirlineReservationSystem.model.Airline;


public class AirlineMapper {
	
	// convert entity to DTO 
	public static AirlineDTO toDTO(Airline airline) {
		AirlineDTO dto = new AirlineDTO();
		dto.setAirlineID(airline.getAirlineID());
		dto.setAirlineName(airline.getAirlineName());
		dto.setContactNumber(airline.getContactNumber());
		dto.setOperationRegion(airline.getOperationRegion());
		return dto;
		
	}
	
	// convert DTO to entity
	public static Airline toEntity(AirlineDTO dto) {
		Airline entity = new Airline();
		
		entity.setAirlineName(dto.getAirlineName());
		entity.setContactNumber(dto.getContactNumber());
		entity.setOperationRegion(dto.getOperationRegion());
		
		return entity;
	}

}
