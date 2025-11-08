package com.muskan.AirlineReservationSystem.ServicesImp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.muskan.AirlineReservationSystem.DTO.AirportDTO;
import com.muskan.AirlineReservationSystem.Mapper.AirportMapper;
import com.muskan.AirlineReservationSystem.model.Airport;
import com.muskan.AirlineReservationSystem.repository.AirlineRepository;
import com.muskan.AirlineReservationSystem.repository.AirportRepository;
import com.muskan.AirlineReservationSystem.service.AirportService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AirportServiceImp implements AirportService {
	
	@Autowired
	private AirportRepository airportRepository;
	
	@Override
	public AirportDTO createAirport(AirportDTO dto) {
		Airport airport = AirportMapper.toEntity(dto);
		Airport saved = airportRepository.save(airport);
		return AirportMapper.toDTO(saved);
	}
	
	@Override
	public AirportDTO getAirportById(int id) {
		Airport airport = airportRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Airport not found with id: " + id));
		return AirportMapper.toDTO(airport);
	}
	@Override
	public AirportDTO updateAirport(int id, AirportDTO dto) {
		Airport airport = airportRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Airport not found with id: " + id));

		airport.setAirportCode(dto.getAirportCode());
		airport.setAirportName(dto.getAirportName());
		airport.setLocation(dto.getLocation());
		airport.setFacilities(dto.getFacilities());

		Airport updated = airportRepository.save(airport);
		return AirportMapper.toDTO(updated);
	}
	
	@Override
	public void deleteAirport(int id) {
		if (!airportRepository.existsById(id)) {
			throw new EntityNotFoundException("Airport not found with id: " + id);
		}
		airportRepository.deleteById(id);
	}
	
	@Override
	public List<AirportDTO> getAllAirports() {
		List<Airport> airports = airportRepository.findAll();
		return airports.stream().map(AirportMapper::toDTO).toList();
	}

	
}
