package com.hms.HotelManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.HotelManagement.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, String> {
}

