package com.hotelbooking.service;

import com.hotelbooking.model.Hotel;
import java.util.List;

public interface HotelService {
    List<Hotel> findAll();
    Hotel findById(Long id);
    Hotel save(Hotel hotel);
    void deleteById(Long id);
}