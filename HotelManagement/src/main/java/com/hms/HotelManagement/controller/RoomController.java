package com.hms.HotelManagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.HotelManagement.entity.Room;
import com.hms.HotelManagement.service.RoomService;

@RestController
@RequestMapping("/api/admin/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @PostMapping
    public Room add(@RequestBody Room room) {
        return service.addRoom(room);
    }

    @PutMapping("/{id}")
    public Room update(@PathVariable Integer id, @RequestBody Room room) {
        return service.updateRoom(id, room);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteRoom(id);
    }

    @GetMapping("/available")
    public List<Room> available() {
        return service.getAvailableRooms();
    }
    
}

