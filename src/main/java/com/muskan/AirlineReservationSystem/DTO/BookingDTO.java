package com.muskan.AirlineReservationSystem.DTO;

public class BookingDTO {
	
	    private Long bookingID;
         
	    private int flightID; 

	    private int PassengerID; 

	    private String paymentStatus;

	   public BookingDTO() {}

	 
	    public BookingDTO(Long bookingID, int flightID, int passengerID, String paymentStatus) {
	        this.bookingID = bookingID;
	    	this.flightID = flightID;
	        this.PassengerID = passengerID;
	        this.paymentStatus = paymentStatus;
	    }
	    
	    public Long getBookingID() {
	        return bookingID;
	    }

	    public void setBookingID(Long bookingID) {
	        this.bookingID = bookingID;
	    }

	    public int getFlightID() {
	        return flightID;
	    }

	    public void setFlightID(int flightID) {
	        this.flightID = flightID;
	    }

	    public int getPassengerID() {
	        return PassengerID;
	    }

	    public void setPassengerID(int PassengerID) {
	        this.PassengerID = PassengerID;
	    }

	    public String getPaymentStatus() {
	        return paymentStatus;
	    }

	    public void setPaymentStatus(String paymentStatus) {
	        this.paymentStatus = paymentStatus;
	    }

	
	    @Override
	    public String toString() {
	        return "Booking{" +
	                ", flightID=" + flightID +
	                ", passengerID=" + PassengerID +
	                ", paymentStatus='" + paymentStatus + '\'' +
	                '}';
	    }
	


}
