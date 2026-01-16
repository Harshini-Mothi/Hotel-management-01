package com.hms.HotelManagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.HotelManagement.entity.Room;
import com.hms.HotelManagement.repository.RoomRepository;

@Service
public class RoomService {

    private final RoomRepository roomRepo;

    public RoomService(RoomRepository roomRepo) {
        this.roomRepo = roomRepo;
    }

    public Room addRoom(Room room) {
        room.setStatus("AVAILABLE");
        return roomRepo.save(room);
    }

    public Room updateRoom(Integer id, Room updated) {
        Room room = roomRepo.findById(id).orElseThrow(() -> new RuntimeException("Room not found"));

        room.setRoomNumber(updated.getRoomNumber());
        room.setRoomType(updated.getRoomNumber());
        room.setPrice(updated.getPrice());
        room.setStatus(updated.getStatus());

        return roomRepo.save(room);
    }

    public void deleteRoom(Integer id) {
        roomRepo.deleteById(id);
    }

    public List<Room> getAvailableRooms() {
        return roomRepo.findByStatus("AVAILABLE");
    }
}

