package com.hotelbooking.service;

import com.hotelbooking.dto.BookingRequestDTO;
import com.hotelbooking.model.Booking;

public interface BookingService {
    Booking create(BookingRequestDTO dto, String username);
}