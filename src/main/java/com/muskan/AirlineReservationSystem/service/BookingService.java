package com.muskan.AirlineReservationSystem.service;

import java.util.List;

import com.muskan.AirlineReservationSystem.DTO.BookingDTO;
import com.muskan.AirlineReservationSystem.model.Booking;


public interface BookingService {
	Booking createBooking (Booking booking);

	BookingDTO createBooking(BookingDTO dto);
	
	List<BookingDTO> getBookingByFlightId(Long flightId);
	
	List<BookingDTO> getBookingByPassengerID(int passengerID);

}
