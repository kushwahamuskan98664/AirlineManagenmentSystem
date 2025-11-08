package com.muskan.AirlineReservationSystem.service;

import java.util.List;

import com.muskan.AirlineReservationSystem.DTO.AirportDTO;
import com.muskan.AirlineReservationSystem.model.Airport;

public interface AirportService {
	
	AirportDTO createAirport(AirportDTO dto);
	AirportDTO getAirportById(int id);
	AirportDTO updateAirport(int id, AirportDTO dto);
	void deleteAirport(int id);
	List<AirportDTO> getAllAirports();
	

}
