package com.muskan.AirlineReservationSystem.ServicesImp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.muskan.AirlineReservationSystem.DTO.AirlineDTO;
import com.muskan.AirlineReservationSystem.Mapper.PassengerMapper;
import com.muskan.AirlineReservationSystem.Mapper.AirlineMapper;
import com.muskan.AirlineReservationSystem.model.Airline;
import com.muskan.AirlineReservationSystem.repository.AirlineRepository;
import com.muskan.AirlineReservationSystem.service.airlineService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AirlineServiceImp implements airlineService {

	@Autowired
	AirlineRepository airlineRepository;
	
	public AirlineDTO createAirline(AirlineDTO airlineDTO) {
		Airline airline = AirlineMapper.toEntity(airlineDTO);
		Airline airlineData = airlineRepository.save(airline);
		
		return AirlineMapper.toDTO(airlineData);
	}

	public List<AirlineDTO> allAirline() {
		List<Airline> airline = airlineRepository.findAll();
		return airline.stream()
				.map(AirlineMapper::toDTO)
				.collect(Collectors.toList());
	}

	public AirlineDTO searchByID(int airlineID) {
		  Airline airline = airlineRepository.findById(airlineID)
				  .orElseThrow(() -> new EntityNotFoundException("airline not found with ID: " + airlineID));
		return AirlineMapper.toDTO(airline);
	}

	public AirlineDTO searchByAirlineName(String airlineName) {
	    Airline airline = airlineRepository.findByAirlineName(airlineName)
	            .orElseThrow(() -> new EntityNotFoundException("Airline not found with name: " + airlineName));

	    return AirlineMapper.toDTO(airline);
	}

	public AirlineDTO searchByoperationRegion(String operationRegion) {
		 Airline airline = airlineRepository.findByOperationRegion(operationRegion)
		            .orElseThrow(() -> new EntityNotFoundException("Airline not found with name: " + operationRegion));

		    return AirlineMapper.toDTO(airline);
	}

	public void deleteairlineById(int airlineID) {
		if(!airlineRepository.existsById(airlineID)) {
			throw new EntityNotFoundException("airline with ID"+airlineID+"not found");
		}
	     airlineRepository.deleteById(airlineID);	
		
	}
	
	 public AirlineDTO updateAirline(int id, AirlineDTO airlineDTO) {
	        Airline airline = airlineRepository.findById(id)
	                .orElseThrow(() -> new EntityNotFoundException("Airline not found with ID: " + id));

	        // update fields
	        airline.setAirlineName(airlineDTO.getAirlineName());
	        airline.setContactNumber(airlineDTO.getContactNumber());
	        airline.setOperationRegion(airlineDTO.getOperationRegion());

	        //Airline updatedAirline = airlineRepository.save(airline);
	        return AirlineMapper.toDTO(airlineRepository.save(airline));
	    }



}
