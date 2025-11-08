package com.muskan.AirlineReservationSystem.controller;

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

import com.muskan.AirlineReservationSystem.DTO.AirlineDTO;
import com.muskan.AirlineReservationSystem.ServicesImp.AirlineServiceImp;
import java.util.*;


@RestController
@RequestMapping("/airline")

public class AirlineController {
	
	@Autowired
	com.muskan.AirlineReservationSystem.ServicesImp.AirlineServiceImp airlineServiceImp;
	
	@PostMapping("/createAirline")
	public ResponseEntity<AirlineDTO> createAirline(@RequestBody AirlineDTO airlineDTO) {
		AirlineDTO savedAirline =airlineServiceImp.createAirline(airlineDTO);
		return ResponseEntity.ok(savedAirline);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<AirlineDTO>> allAirline(){
		List<AirlineDTO> airlines = airlineServiceImp.allAirline();
		return ResponseEntity.ok(airlines);
	}
	
	@GetMapping("/findByID/{airlineID}")
	public ResponseEntity<AirlineDTO> searchByID(@PathVariable int airlineID){
		return ResponseEntity.ok(airlineServiceImp.searchByID(airlineID));
	}
	
	@GetMapping("/findByName/{airlineName}")
	public ResponseEntity<AirlineDTO> searchByairlineName(@PathVariable String airlineName){
		return ResponseEntity.ok(airlineServiceImp.searchByAirlineName(airlineName));
	}
	
	@GetMapping("/findByoperationRegion/{operationRegion}")
	public ResponseEntity<AirlineDTO> searchByoperationRegion(@PathVariable String operationRegion){
		return ResponseEntity.ok(airlineServiceImp.searchByoperationRegion(operationRegion));
	}
	
	 @DeleteMapping("/delete/{airlineID}")
	    public ResponseEntity<String> DeletePassenger(@PathVariable int airlineID){
	    	airlineServiceImp.deleteairlineById(airlineID);
	    	return ResponseEntity.ok("airline deleted successfull");
	    }
	 
	 @PutMapping("/update/{id}")
	    public ResponseEntity<AirlineDTO> updateAirline(
	            @PathVariable int id,
	            @RequestBody AirlineDTO airlineDTO) {
	        AirlineDTO updated = airlineServiceImp.updateAirline(id, airlineDTO);
	        return ResponseEntity.ok(updated);
	    }

	
}
