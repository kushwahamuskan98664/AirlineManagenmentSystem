package com.muskan.AirlineReservationSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.muskan.AirlineReservationSystem.DTO.BookingDTO;
import com.muskan.AirlineReservationSystem.DTO.PassengerDTO;
import com.muskan.AirlineReservationSystem.Mapper.BookingMapper;
import com.muskan.AirlineReservationSystem.ServicesImp.BookingServiceImp;
import com.muskan.AirlineReservationSystem.model.Booking;
import com.muskan.AirlineReservationSystem.repository.BookingRepository;
import com.muskan.AirlineReservationSystem.service.BookingService;
import java.util.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

	@Autowired
	private BookingServiceImp BookingServiceImp;
	
	@PostMapping("/createBookings")
    public ResponseEntity<BookingDTO> createBooking(@RequestBody BookingDTO bookingDTO) {
        BookingDTO createdBooking = BookingServiceImp.createBooking(bookingDTO);
        return ResponseEntity.ok(createdBooking);
    }
	
	@GetMapping("/booking/{passengerID}")
	public ResponseEntity<List<BookingDTO>> getBookingByPassengerID(@PathVariable int passengerID ){
		List<BookingDTO> bookings = BookingServiceImp.getBookingByPassengerID(passengerID);
		return ResponseEntity.ok(bookings);
	}
	
	
	 @GetMapping("/allBookings")
	    public ResponseEntity<List<BookingDTO>> getAllBookings(){
	    	List<BookingDTO> allBookings = BookingServiceImp.getAllBookings();
	    	return ResponseEntity.ok(allBookings);
	    }
	
	@GetMapping("/{flightId}")
	public ResponseEntity<List<BookingDTO>> getBookingByFlightID(@PathVariable Long flightId ){
		List<BookingDTO> bookings = BookingServiceImp.getBookingByFlightId(flightId);
		return ResponseEntity.ok(bookings);
	}
	
	
	

}
