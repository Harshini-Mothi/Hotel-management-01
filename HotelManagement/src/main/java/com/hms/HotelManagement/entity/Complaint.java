package com.hms.HotelManagement.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "complaints")
public class Complaint {

    @Id
    private String complaintId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User customer;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        OPEN, IN_PROGRESS, RESOLVED
    }

    // getters & setters
}

