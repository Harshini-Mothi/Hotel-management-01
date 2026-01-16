package com.hms.HotelManagement.entity;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.temporal.Temporal;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    private String bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User customer;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    private LocalDate checkIn;
    private LocalDate checkOut;
    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        CONFIRMED, CANCELLED, COMPLETED
    }

	public void setBookingId(String string) {
		// TODO Auto-generated method stub
		
	}
	public User getCustomer() {
        return customer;
    }

	public Room getRoom() {
		return room;
	}

	public void setStatus(Status confirmed) {
		// TODO Auto-generated method stub
		
	}

	public Object getTotalAmount() {
		// TODO Auto-generated method stub
		return null;
	}

	 public String getBookingId() {
	        return bookingId;
	    }


	public Temporal getCheckOut() {
		return checkOut;
	}

	public LocalDate getCheckIn() {
        return checkIn;
    }
	

    // getters & setters
}

