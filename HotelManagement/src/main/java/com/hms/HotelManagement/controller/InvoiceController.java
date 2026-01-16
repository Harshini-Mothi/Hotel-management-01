package com.hms.HotelManagement.controller;

import org.springframework.web.bind.annotation.*;

import com.hms.HotelManagement.entity.*;
import com.hms.HotelManagement.repository.*;
import com.hms.HotelManagement.service.*;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    private final BookingRepository bookingRepo;
    private final BillService billService;

    public InvoiceController(BookingRepository bookingRepo, BillService billService) {
        this.bookingRepo = bookingRepo;
        this.billService = billService;
    }

    @GetMapping("/{bookingId}")
    public BillDTO generateInvoice(@PathVariable String bookingId) {
        Booking booking = bookingRepo.findById(bookingId).orElseThrow();
        return billService.generateBill(booking);
    }
}
