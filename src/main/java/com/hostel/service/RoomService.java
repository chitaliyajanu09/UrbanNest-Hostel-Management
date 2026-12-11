package com.hostel.service;

import com.hostel.entity.Room;
import com.hostel.repository.RoomRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Get all rooms - Room Number ke ascending order me
    public List<Room> getAllRooms() {
        return roomRepository.findAllByOrderByRoomNumberAsc();
    }

    // Add room
    public Room addRoom(Room room) {

        calculateRoomDetails(room);

        return roomRepository.save(room);
    }

    // Update room
    public Room updateRoom(Room room) {

        calculateRoomDetails(room);

        return roomRepository.save(room);
    }

    // Delete room
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    // Get room by ID
    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    // Calculate available beds and status
    private void calculateRoomDetails(Room room) {

        int availableBeds =
                room.getCapacity() - room.getOccupiedBeds();

        if (availableBeds < 0) {
            availableBeds = 0;
        }

        room.setAvailableBeds(availableBeds);

        if (availableBeds == 0) {
            room.setStatus("Full");
        } else {
            room.setStatus("Available");
        }
    }
}