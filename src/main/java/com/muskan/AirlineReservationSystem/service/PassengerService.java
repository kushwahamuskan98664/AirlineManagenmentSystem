package com.muskan.AirlineReservationSystem.service;

import com.muskan.AirlineReservationSystem.DTO.PassengerDTO;

public interface PassengerService {
	
	void deletePassengerById(int passengerId);
	PassengerDTO updatePassenger(int passengerId, PassengerDTO passengerDTO);
    PassengerDTO getPassengerById(int passengerId);
    PassengerDTO findByPassportNumber(String PassportNumber);
    PassengerDTO findByEmail(String email) ;
    

}
