package com.sathish.hostel.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathish.hostel.entity.Room;
import com.sathish.hostel.repository.RoomRepository;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository repo;

    @Override
    public List<Room> getAllRooms() {
        return repo.findAll();
    }

    // LIST OF OCCUPIED BEDS (FOR UI GRID)
    @Override
    public List<String> getOccupiedBeds() {
        return List.of(
            "A1", "A2",
            "B3",
            "C4",
            "D1"
        );
    }

    // COUNT FOR DASHBOARD CARDS
    @Override
    public int getOccupiedBedCount() {
        return getOccupiedBeds().size();
    }
}