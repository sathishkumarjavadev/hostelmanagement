package com.sathish.hostel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sathish.hostel.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
}