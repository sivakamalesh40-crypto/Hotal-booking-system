package com.hotelbooking.service;

import com.hotelbooking.model.Room;
import java.time.LocalDate;
import java.util.List;

public interface RoomService {
    List<Room> findByHotelId(Long hotelId);
    List<Room> findAvailableRooms(Long hotelId, LocalDate checkIn, LocalDate checkOut);
    Room findById(Long id);
    Room save(Room room);
    void deleteById(Long id);
}