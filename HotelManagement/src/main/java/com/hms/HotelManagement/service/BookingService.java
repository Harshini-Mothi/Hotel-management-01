package com.hms.HotelManagement.service;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import com.hms.HotelManagement.entity.*;
import com.hms.HotelManagement.repository.*;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;
    private final RoomRepository roomRepo;

    public BookingService(BookingRepository bookingRepo, RoomRepository roomRepo) {
        this.bookingRepo = bookingRepo;
        this.roomRepo = roomRepo;
    }

    public Booking bookRoom(Booking booking) {
        booking.setBookingId(UUID.randomUUID().toString());
        booking.setStatus(Booking.Status.CONFIRMED);

        Room room = booking.getRoom();
        room.setStatus("BOOKED");
        roomRepo.save(room);

        return bookingRepo.save(booking);
    }

    public List<Booking> bookingHistory(String userId) {
        return bookingRepo.findByCustomerUserId(userId);
    }

    public Booking cancelBooking(String bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow();
        booking.setStatus(Booking.Status.CANCELLED);

        Room room = booking.getRoom();
        room.setStatus("AVAILABLE");
        roomRepo.save(room);

        return bookingRepo.save(booking);
    }

}


