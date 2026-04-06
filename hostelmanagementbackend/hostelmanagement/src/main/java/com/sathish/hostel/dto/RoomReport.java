package com.sathish.hostel.dto;

import java.util.List;

public class RoomReport {

    private List<String> allBeds;
    private List<String> occupiedBeds;

    public RoomReport(List<String> allBeds, List<String> occupiedBeds) {
        this.allBeds = allBeds;
        this.occupiedBeds = occupiedBeds;
    }

    public List<String> getAllBeds() {
        return allBeds;
    }

    public List<String> getOccupiedBeds() {
        return occupiedBeds;
    }
}