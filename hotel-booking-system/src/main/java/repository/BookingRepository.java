package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Booking;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByRoomId(Long roomId);
}