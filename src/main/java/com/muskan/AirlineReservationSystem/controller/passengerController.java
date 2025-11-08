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
import java.util.*;

import com.muskan.AirlineReservationSystem.DTO.PassengerDTO;
import com.muskan.AirlineReservationSystem.ServicesImp.PassengerServiceImp;

@RestController
@RequestMapping("/api/PassengerController")
public class passengerController {
	
	
	@Autowired
    private PassengerServiceImp passengerServiceImp;
	
	@GetMapping
    public String getPassengers() {
        return " passengers Controller";
    }

    @PostMapping("/add")
    public ResponseEntity<PassengerDTO> createPassenger(@RequestBody PassengerDTO passengerDTO) {
        PassengerDTO savedPassenger = passengerServiceImp.createPassenger(passengerDTO);
        return ResponseEntity.ok(savedPassenger);
    }	
    
    @GetMapping("/all")
    public ResponseEntity<List<PassengerDTO>> getAllPassengers(){
    	List<PassengerDTO> AllPassengers = passengerServiceImp.getAllPassengers();
    	
    	return ResponseEntity.ok(AllPassengers);
    }
    
    @GetMapping("/user/{passengerId}")
    public ResponseEntity<PassengerDTO> getPassengerById(@PathVariable int passengerId) {
        return ResponseEntity.ok(passengerServiceImp.getPassengerById(passengerId));
    }
    
    @DeleteMapping("/delete/{PassengerID}")
    public ResponseEntity<String> DeletePassenger(@PathVariable int PassengerID){
    	passengerServiceImp.deletePassengerById(PassengerID);
    	
    	return ResponseEntity.ok("Passenger deleted successfull");
    }
    
    @PutMapping("/user/update/{passengerId}")
    public ResponseEntity<PassengerDTO> updatePassenger(@PathVariable int passengerId,
                                                        @RequestBody PassengerDTO passengerDTO) {
        return ResponseEntity.ok(passengerServiceImp.updatePassenger(passengerId, passengerDTO));
    }
    
    @GetMapping("/search/passport/{PassportNumber}")
    public ResponseEntity<PassengerDTO> searchByPassport(@PathVariable String PassportNumber){
    	return ResponseEntity.ok(passengerServiceImp.findByPassportNumber(PassportNumber));
    }
    
    @GetMapping("/search/email/{email}")
    public ResponseEntity<PassengerDTO> findByemail(@PathVariable String email){
    	return ResponseEntity.ok(passengerServiceImp.findByEmail(email));
    }
    
    
    
    

}
