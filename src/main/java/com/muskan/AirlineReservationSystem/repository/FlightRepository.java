package com.muskan.AirlineReservationSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muskan.AirlineReservationSystem.model.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Integer> {

	Optional<Flight> findByFlightNumber(String flightNumber);
}
