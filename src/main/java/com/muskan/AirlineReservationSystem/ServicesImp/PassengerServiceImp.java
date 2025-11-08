package com.muskan.AirlineReservationSystem.ServicesImp;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.muskan.AirlineReservationSystem.DTO.PassengerDTO;
import com.muskan.AirlineReservationSystem.Mapper.PassengerMapper;
import com.muskan.AirlineReservationSystem.model.Passenger;
import com.muskan.AirlineReservationSystem.repository.PassengerRepositiory;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PassengerServiceImp {
	
	@Autowired
	private PassengerRepositiory repo;
	
	public PassengerDTO createPassenger(PassengerDTO dto) {
		
		 Passenger passenger = PassengerMapper.toEntity(dto);
		 
		 Passenger savedPassenger = repo.save(passenger);
		 
		return PassengerMapper.toDTO(savedPassenger);
		
	}

	public List<PassengerDTO> getAllPassengers() {
		   List<Passenger> passenger = repo.findAll(); 
		
		return passenger.stream()
				.map(PassengerMapper::toDTO)
				.collect(Collectors.toList());
	}

	public void deletePassengerById(int passengerID) {
		
		if(!repo.existsById(passengerID)) {
			throw new EntityNotFoundException("Passenger with ID"+passengerID+"not found");
		}
		repo.deleteById(passengerID);	
	}

	public PassengerDTO updatePassenger(int passengerId, PassengerDTO passengerDTO) {
		Passenger existingPassenger = repo.findById(passengerId)
                .orElseThrow(() -> new EntityNotFoundException("Passenger not found with ID: " + passengerId));

		existingPassenger.setFirstName(passengerDTO.getFirstName());
		existingPassenger.setLastName(passengerDTO.getLastName());
		existingPassenger.setEmail(passengerDTO.getEmail());
		existingPassenger.setPassportNumber(passengerDTO.getPassportNumber());
		                       
		return PassengerMapper.toDTO(repo.save(existingPassenger));
	}

	public PassengerDTO getPassengerById(int passengerId) {
        Passenger passenger = repo.findById(passengerId)
                .orElseThrow(() -> new EntityNotFoundException("Passenger not found with ID: " + passengerId));
        return PassengerMapper.toDTO(passenger);
    }

	public PassengerDTO findByPassportNumber(String PassportNumber) {
		Passenger passenger = repo.findByPassportNumber(PassportNumber)
				                  .orElseThrow(()->new EntityNotFoundException("Passenger not found with passport number: " + PassportNumber));
		return PassengerMapper.toDTO(passenger);
	}
	
	public PassengerDTO findByEmail(String email) {
		Passenger passenger = repo.findByemail(email)
				.orElseThrow(()->new EntityNotFoundException("Passenger not found with email number: " + email));
		
		return PassengerMapper.toDTO(passenger);
	}
	

	
	
}
