package com.muskan.AirlineReservationSystem.ServicesImp;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.muskan.AirlineReservationSystem.DTO.BookingDTO;
import com.muskan.AirlineReservationSystem.DTO.PassengerDTO;
import com.muskan.AirlineReservationSystem.Mapper.BookingMapper;
import com.muskan.AirlineReservationSystem.Mapper.PassengerMapper;
import com.muskan.AirlineReservationSystem.model.Booking;
import com.muskan.AirlineReservationSystem.model.Flight;
import com.muskan.AirlineReservationSystem.model.Passenger;
import com.muskan.AirlineReservationSystem.repository.BookingRepository;
import com.muskan.AirlineReservationSystem.repository.FlightRepository;
import com.muskan.AirlineReservationSystem.repository.PassengerRepositiory;
import com.muskan.AirlineReservationSystem.repository.PassengerRepositiory;


import com.muskan.AirlineReservationSystem.service.BookingService;

@Service
public  class BookingServiceImp implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private PassengerRepositiory passengerRepository;

    @Override
    public BookingDTO createBooking(BookingDTO dto) {
        // 🔍 Step 1: Fetch Flight and Passenger from DB
        Flight flight = flightRepository.findById(dto.getFlightID())
            .orElseThrow(() -> new IllegalArgumentException("Flight not found"));

        Passenger passenger = passengerRepository.findById(dto.getPassengerID())
            .orElseThrow(() -> new IllegalArgumentException("Passenger not found"));

        // 🔁 Step 2: Map DTO to Entity
        Booking booking = BookingMapper.toEntity(dto, flight, passenger);

        // 💾 Step 3: Save to DB
        Booking savedBooking = bookingRepository.save(booking);

        // 🔁 Step 4: Convert back to DTO and return
        return BookingMapper.toDTO(savedBooking);
    }

	public List<BookingDTO> getBookingByFlightId(Long flightId) {
		List<Booking> bookings = bookingRepository.findByFlightFlightId(flightId);
		
		
		return bookings.stream()
		        .map(BookingMapper::toDTO)
		        .collect(Collectors.toList());
	}

	@Override
	public Booking createBooking(Booking booking) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<BookingDTO> getBookingByPassengerID(int passengerID) {
		List<Booking> bookings = bookingRepository.findByPassenger_PassengerID(passengerID);
		
		return  bookings.stream()
				.map(BookingMapper::toDTO)
				.toList();
	    
	}

	public List<BookingDTO> getAllBookings() {
		   List<Booking> bookings = bookingRepository.findAll(); 
		
		return bookings.stream()
				.map(BookingMapper::toDTO)
				.collect(Collectors.toList());
	}

	

}
