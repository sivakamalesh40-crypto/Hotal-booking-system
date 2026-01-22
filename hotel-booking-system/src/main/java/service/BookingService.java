package service;

import dto.BookingRequestDTO;
import model.Booking;

public interface BookingService {
    Booking create(BookingRequestDTO dto, String username);

	void saveBooking(Booking booking);
}