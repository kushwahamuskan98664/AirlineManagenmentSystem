package com.muskan.AirlineReservationSystem.DTO;

import java.time.LocalDate;

public class PaymentDTO {

    private Long bookingId; // referring to booking details
    private String paymentMethod;
    private double amount;
    private LocalDate transactionDateTime;

    // No-arg constructor
    public PaymentDTO() {}

    // All-arg constructor
    public PaymentDTO(Long booking, String paymentMethod, double amount, LocalDate transactionDateTime) {
        this.bookingId = booking;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.transactionDateTime = transactionDateTime;
    }

    // Getters and Setters
    public Long getBooking() {
        return bookingId;
    }

    public void setBooking(Long booking) {
        this.bookingId = booking;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getTransactionDateTime() {
        return transactionDateTime;
    }

    public void setTransactionDateTime(LocalDate transactionDateTime) {
        this.transactionDateTime = transactionDateTime;
    }

    @Override
    public String toString() {
        return "PaymentDTO{" +
                "booking=" + bookingId +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", amount=" + amount +
                ", transactionDateTime=" + transactionDateTime +
                '}';
    }
}
