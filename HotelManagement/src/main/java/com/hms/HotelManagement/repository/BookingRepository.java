package com.hms.HotelManagement.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.HotelManagement.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, String> {

	List<Booking> findByCustomerUserId(String userId);
}

