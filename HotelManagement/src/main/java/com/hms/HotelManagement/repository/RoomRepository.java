package com.hms.HotelManagement.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.HotelManagement.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Integer> {

	List<Room> findByStatus(String string);
}

