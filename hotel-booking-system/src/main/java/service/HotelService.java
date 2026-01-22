package service;

import java.util.List;

import model.Hotel;

public interface HotelService {
    List<Hotel> findAll();
    Hotel findById(Long id);
    Hotel save(Hotel hotel);
    void deleteById(Long id);
	Hotel getHotelById(Long hotelId);
}