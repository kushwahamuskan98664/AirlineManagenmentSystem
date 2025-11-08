package com.muskan.AirlineReservationSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muskan.AirlineReservationSystem.model.Booking;
import com.muskan.AirlineReservationSystem.model.Flight;
import com.muskan.AirlineReservationSystem.model.Airline;
import com.muskan.AirlineReservationSystem.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {

	List<Booking> findByFlightFlightId(Long flightId);

	List<Booking> findByPassenger_PassengerID(int passengerID);

}
