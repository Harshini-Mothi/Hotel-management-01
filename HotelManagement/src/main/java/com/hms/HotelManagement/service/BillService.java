package com.hms.HotelManagement.service;

import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import com.hms.HotelManagement.entity.*;

@Service
public class BillService {

    public BillDTO generateBill(Booking booking) {
        BillDTO bill = new BillDTO();
        bill.bookingId = booking.getBookingId();
        bill.customerName = booking.getCustomer().getFullName();
        bill.roomNumber = booking.getRoom().getRoomNumber();

        long days = ChronoUnit.DAYS.between(
                booking.getCheckIn(),
                booking.getCheckOut());

        bill.days = days;
        bill.roomPrice = booking.getRoom().getPrice();
        bill.totalAmount = days * bill.roomPrice;

        return bill;
    }
}

