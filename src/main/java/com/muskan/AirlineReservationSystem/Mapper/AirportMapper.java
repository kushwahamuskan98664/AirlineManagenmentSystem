package com.muskan.AirlineReservationSystem.Mapper;

import com.muskan.AirlineReservationSystem.DTO.AirportDTO;
import com.muskan.AirlineReservationSystem.model.Airport;

public class AirportMapper {
	
	// Convert Entity → DTO
		public static AirportDTO toDTO(Airport airport) {
			AirportDTO dto = new AirportDTO();
			dto.setAirportCode(airport.getAirportCode());
			dto.setAirportName(airport.getAirportName());
			dto.setLocation(airport.getLocation());
			dto.setFacilities(airport.getFacilities());
			return dto;
		}
		
		// Convert DTO → Entity
		public static Airport toEntity(AirportDTO dto) {
			Airport airport = new Airport();
			airport.setAirportCode(dto.getAirportCode());
			airport.setAirportName(dto.getAirportName());
			airport.setLocation(dto.getLocation());
			airport.setFacilities(dto.getFacilities());
			return airport;
		}

}
