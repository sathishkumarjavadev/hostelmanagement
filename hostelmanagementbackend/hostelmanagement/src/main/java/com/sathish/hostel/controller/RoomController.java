package com.sathish.hostel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sathish.hostel.dto.RoomStats;
import com.sathish.hostel.service.StudentService;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/stats")
    public RoomStats getRoomStats() {

        final int totalRooms = 10;
        final int bedsPerRoom = 4;
        final int totalBeds = totalRooms * bedsPerRoom;

        int occupiedBeds = studentService.getOccupiedBeds().size();
        int availableBeds = totalBeds - occupiedBeds;

        return new RoomStats(
                totalRooms,
                totalBeds,
                occupiedBeds,
                availableBeds
        );
    }
}