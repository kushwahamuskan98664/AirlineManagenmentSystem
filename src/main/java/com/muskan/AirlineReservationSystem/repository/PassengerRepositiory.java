package com.muskan.AirlineReservationSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muskan.AirlineReservationSystem.model.Flight;
import com.muskan.AirlineReservationSystem.model.Passenger;

@Repository
public interface PassengerRepositiory extends JpaRepository<Passenger, Integer> {

	Optional<Passenger> findByPassportNumber(String PassportNumber);
	Optional<Passenger> findByemail(String email);

}
