package repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelId(Long hotelId);
}