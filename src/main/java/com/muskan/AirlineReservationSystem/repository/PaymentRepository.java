package com.muskan.AirlineReservationSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muskan.AirlineReservationSystem.model.Flight;
import com.muskan.AirlineReservationSystem.model.Airline;
import com.muskan.AirlineReservationSystem.model.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

}
