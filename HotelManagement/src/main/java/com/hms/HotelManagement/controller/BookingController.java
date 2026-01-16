package com.hms.HotelManagement.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.hms.HotelManagement.entity.Booking;
import com.hms.HotelManagement.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking book(@RequestBody Booking booking) {
        return service.bookRoom(booking);
    }

    @GetMapping("/history/{userId}")
    public List<Booking> history(@PathVariable String userId) {
        return service.bookingHistory(userId);
    }

    @PutMapping("/cancel/{bookingId}")
    public Booking cancel(@PathVariable String bookingId) {
        return service.cancelBooking(bookingId);
    }
}


