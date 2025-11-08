package com.muskan.AirlineReservationSystem.Mapper;

import com.muskan.AirlineReservationSystem.DTO.FlightDTO;
import com.muskan.AirlineReservationSystem.model.Flight;

public class FlightMapper {

    public static FlightDTO toDTO(Flight flight) {
        FlightDTO dto = new FlightDTO();
        dto.setFlightId(flight.getFlightId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setDepartureDateTime(flight.getDepartureDateTime());
        dto.setArrivalDateTime(flight.getArrivalDateTime());
        dto.setOriginAirportCode(flight.getOriginAirportCode());
        dto.setDestinationAirportCode(flight.getDestinationAirportCode());
        dto.setAvailableSeats(flight.getAvailableSeats());
        return dto;
    }

    public static Flight toEntity(FlightDTO dto) {
        Flight flight = new Flight();
        flight.setFlightId(dto.getFlightId());
        flight.setFlightNumber(dto.getFlightNumber());
        flight.setDepartureDateTime(dto.getDepartureDateTime());
        flight.setArrivalDateTime(dto.getArrivalDateTime());
        flight.setOriginAirportCode(dto.getOriginAirportCode());
        flight.setDestinationAirportCode(dto.getDestinationAirportCode());
        flight.setAvailableSeats(dto.getAvailableSeats());
        return flight;
    }
}

