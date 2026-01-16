package com.hms.HotelManagement.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.hms.HotelManagement.entity.*;
import com.hms.HotelManagement.repository.*;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final BookingRepository bookingRepo;

    public PaymentService(PaymentRepository paymentRepo, BookingRepository bookingRepo) {
        this.paymentRepo = paymentRepo;
        this.bookingRepo = bookingRepo;
    }

    public Payment makePayment(String bookingId, String method) {

        Booking booking = bookingRepo.findById(bookingId).orElseThrow();

        Payment payment = new Payment();
        payment.setPaymentId(UUID.randomUUID().toString());
        payment.setBooking(booking);
        payment.setAmount(booking.getTotalAmount());
        payment.setMethod(method);
        payment.setStatus(Payment.Status.SUCCESS);

        return paymentRepo.save(payment);
    }
}

