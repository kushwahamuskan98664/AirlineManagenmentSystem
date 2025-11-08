package com.muskan.AirlineReservationSystem.service;

import java.util.List;

import com.muskan.AirlineReservationSystem.DTO.FlightDTO;

public interface FlightService {
    FlightDTO createFlight(FlightDTO dto);
    FlightDTO updateFlight(int id, FlightDTO dto);
    void deleteFlight(int id);
    FlightDTO getFlightById(int id);
    List<FlightDTO> getAllFlights();
}
