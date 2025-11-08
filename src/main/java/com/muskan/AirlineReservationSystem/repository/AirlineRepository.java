package com.muskan.AirlineReservationSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muskan.AirlineReservationSystem.model.Airline;
@Repository
public interface AirlineRepository extends JpaRepository<Airline, Integer> {

	Optional<Airline> findByAirlineName(String airlineName);

	Optional<Airline> findByOperationRegion(String operationRegion);

}
