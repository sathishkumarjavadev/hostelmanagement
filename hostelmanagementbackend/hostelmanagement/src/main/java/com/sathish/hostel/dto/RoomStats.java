package com.sathish.hostel.dto;

public class RoomStats {

    private int totalRooms;
    private int totalBeds;
    private int occupiedBeds;
    private int availableBeds;

    public RoomStats(int totalRooms, int totalBeds, int occupiedBeds, int availableBeds) {
        this.totalRooms = totalRooms;
        this.totalBeds = totalBeds;
        this.occupiedBeds = occupiedBeds;
        this.availableBeds = availableBeds;
    }

    public int getTotalRooms() { return totalRooms; }
    public int getTotalBeds() { return totalBeds; }
    public int getOccupiedBeds() { return occupiedBeds; }
    public int getAvailableBeds() { return availableBeds; }
}