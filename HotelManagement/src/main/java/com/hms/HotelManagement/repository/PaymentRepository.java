package com.hms.HotelManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.HotelManagement.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, String> {
}

