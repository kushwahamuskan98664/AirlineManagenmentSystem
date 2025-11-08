package com.muskan.AirlineReservationSystem.ServicesImp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.muskan.AirlineReservationSystem.DTO.FlightDTO;
import com.muskan.AirlineReservationSystem.Mapper.FlightMapper;
import com.muskan.AirlineReservationSystem.model.Flight;
import com.muskan.AirlineReservationSystem.repository.FlightRepository;
import com.muskan.AirlineReservationSystem.service.FlightService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Override
    public FlightDTO createFlight(FlightDTO dto) {
        Flight flight = FlightMapper.toEntity(dto);
        Flight saved = flightRepository.save(flight);
        return FlightMapper.toDTO(saved);
    }

    @Override
    public FlightDTO updateFlight(int id, FlightDTO dto) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id));

        flight.setFlightNumber(dto.getFlightNumber());
        flight.setDepartureDateTime(dto.getDepartureDateTime());
        flight.setArrivalDateTime(dto.getArrivalDateTime());
        flight.setOriginAirportCode(dto.getOriginAirportCode());
        flight.setDestinationAirportCode(dto.getDestinationAirportCode());
        flight.setAvailableSeats(dto.getAvailableSeats());

        Flight updated = flightRepository.save(flight);
        return FlightMapper.toDTO(updated);
    }

    @Override
    public void deleteFlight(int id) {
        if (!flightRepository.existsById(id)) {
            throw new RuntimeException("Flight not found with id: " + id);
        }
        flightRepository.deleteById(id);
    }

    @Override
    public FlightDTO getFlightById(int id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found with id: " + id));
        return FlightMapper.toDTO(flight);
    }

    @Override
    public List<FlightDTO> getAllFlights() {
        return flightRepository.findAll()
                .stream()
                .map(FlightMapper::toDTO)
                .collect(Collectors.toList());
    }
}

