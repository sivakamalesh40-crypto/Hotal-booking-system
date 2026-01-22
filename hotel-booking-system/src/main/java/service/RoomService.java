package service;

import java.time.LocalDate;
import java.util.List;

import model.Room;

public interface RoomService {
    List<Room> findByHotelId(Long hotelId);
    List<Room> findAvailableRooms(Long hotelId, LocalDate checkIn, LocalDate checkOut);
    Room findById(Long id);
    Room save(Room room);
    void deleteById(Long id);
	Object getRoomsByHotel(Long hotelId);
	Room getRoomById(Long roomId);
}