package com.hotelbooking.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequestDTO {

    private Long roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
}