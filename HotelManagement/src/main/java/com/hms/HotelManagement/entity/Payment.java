package com.hms.HotelManagement.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    private String paymentId;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    private Double amount;
    private String method;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        SUCCESS, FAILED
    }

	public void setPaymentId(String string) {
		// TODO Auto-generated method stub
		
	}

	public void setBooking(Booking booking2) {
		// TODO Auto-generated method stub
		
	}

	public void setAmount(Object totalAmount) {
		// TODO Auto-generated method stub
		
	}

	public void setMethod(String method2) {
		// TODO Auto-generated method stub
		
	}

	public void setStatus(Status success) {
		// TODO Auto-generated method stub
		
	}

    // getters & setters
}
