package com.muskan.AirlineReservationSystem.model;

import jakarta.persistence.Column;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class Payment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long PaymentID;
	
	 @OneToOne
	 @JoinColumn(name = "booking_id", nullable = false)
	 private Booking booking;
	 private String PaymentMethod;
	 private double Amount;
	 private LocalDate TransactionDateTime;
	 
	 
	public Long getPaymentID() {
		return PaymentID;
	}
	public void setPaymentID(int paymentID) {
		PaymentID = (long) paymentID;
	}
	public Booking getBookingID() {
		return booking;
	}
	public void setBookingID(Booking bookingID) {
		this.booking = bookingID;
	}
	public String getPaymentMethod() {
		return PaymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		PaymentMethod = paymentMethod;
	}
	public double getAmount() {
		return Amount;
	}
	public void setAmount(double amount) {
		Amount = amount;
	}
	public LocalDate getTransactionDateTime() {
		return TransactionDateTime;
	}
	public void setTransactionDateTime(LocalDate transactionDateTime) {
		TransactionDateTime = transactionDateTime;
	}
	
	public Payment() {}
	
	public Payment(Long paymentID, Booking bookingID, String paymentMethod, double amount,
			LocalDate transactionDateTime) {
		super();
		PaymentID = (long) paymentID;
		booking = bookingID;
		PaymentMethod = paymentMethod;
		Amount = amount;
		TransactionDateTime = transactionDateTime;
	}
	@Override
	public String toString() {
		return "payment [PaymentID=" + PaymentID + ", bookingID=" + booking + ", PaymentMethod=" + PaymentMethod
				+ ", Amount=" + Amount + ", TransactionDateTime=" + TransactionDateTime + "]";
	}
	 
	 
   
}
