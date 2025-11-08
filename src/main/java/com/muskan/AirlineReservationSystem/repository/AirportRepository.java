package com.muskan.AirlineReservationSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muskan.AirlineReservationSystem.model.Airport;

@Repository
public interface AirportRepository extends JpaRepository<Airport, Integer> {
	Optional<Airport> findByAirportCode(String airportCode);

}
