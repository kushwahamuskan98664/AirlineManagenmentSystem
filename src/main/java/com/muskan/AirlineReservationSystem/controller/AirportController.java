package com.muskan.AirlineReservationSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.muskan.AirlineReservationSystem.DTO.AirportDTO;
import com.muskan.AirlineReservationSystem.service.AirportService;

@RestController
@RequestMapping("/airports")
public class AirportController {

	@Autowired
	private AirportService airportService;

	@PostMapping
	public ResponseEntity<AirportDTO> createAirport(@RequestBody AirportDTO dto) {
		return ResponseEntity.ok(airportService.createAirport(dto));
	}

	@GetMapping("/{id}")
	public ResponseEntity<AirportDTO> getAirportById(@PathVariable int id) {
		return ResponseEntity.ok(airportService.getAirportById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AirportDTO> updateAirport(@PathVariable int id, @RequestBody AirportDTO dto) {
		return ResponseEntity.ok(airportService.updateAirport(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAirport(@PathVariable int id) {
		airportService.deleteAirport(id);
		return ResponseEntity.ok("Airport deleted successfully");
	}

	@GetMapping
	public ResponseEntity<List<AirportDTO>> getAllAirports() {
		return ResponseEntity.ok(airportService.getAllAirports());
	}
}
