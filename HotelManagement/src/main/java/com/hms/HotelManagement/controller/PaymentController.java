package com.hms.HotelManagement.controller;

import org.springframework.web.bind.annotation.*;

import com.hms.HotelManagement.entity.Payment;
import com.hms.HotelManagement.service.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/{bookingId}")
    public Payment pay(@PathVariable String bookingId,
                       @RequestParam String method) {
        return service.makePayment(bookingId, method);
    }
}

