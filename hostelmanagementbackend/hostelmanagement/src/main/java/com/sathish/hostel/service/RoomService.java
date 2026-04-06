package com.sathish.hostel.service;

import java.util.List;
import com.sathish.hostel.entity.Room;

public interface RoomService {

    List<Room> getAllRooms();

    List<String> getOccupiedBeds();

    int getOccupiedBedCount();
}