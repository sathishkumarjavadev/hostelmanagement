package com.sathish.hostel.config;
import java.util.ArrayList;
import java.util.List;
public class RoomConfig{
    public static final int TOTAL_ROOMS = 10;
    public static final int BEDS_PER_ROOM=4;
    public static List<String> getAllBeds(){
        List<String> beds = new ArrayList<>();
        char room = 'A';
        for (int i=0;i<TOTAL_ROOMS;i++){
            for (int j=1;j<=BEDS_PER_ROOM;j++)
            {
                beds.add(room+""+j);
            }
            room++;
        }
        return beds;
    }}