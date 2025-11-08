package com.muskan.AirlineReservationSystem.Mapper;

import com.muskan.AirlineReservationSystem.DTO.BookingDTO;
import com.muskan.AirlineReservationSystem.model.Booking;
import com.muskan.AirlineReservationSystem.model.Flight;
import com.muskan.AirlineReservationSystem.model.Passenger;

public class BookingMapper{
	
	// Convert Entity to DTO
	public static BookingDTO toDTO(Booking booking) {
		BookingDTO dto = new BookingDTO();
		dto.setBookingID(booking.getBookingID());
		dto.setFlightID(booking.getFlight().getFlightId());
		dto.setPassengerID(booking.getPassenger().getPassengerID());
		dto.setPaymentStatus(booking.getPaymentStatus());
		return dto;
	}
	
	//Convert DTO to Entity (Required Flight and Passenger entities to be pre-fetched)
	public static Booking toEntity(BookingDTO dto, Flight flight, Passenger passenger) {
		Booking booking = new Booking();
	
		booking.setBookingID(dto.getBookingID());
		booking.setFlight(flight);
		booking.setPassenger(passenger);
		booking.setPaymentStatus(dto.getPaymentStatus());
		return booking;
	
	}	
	
}
