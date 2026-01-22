package com.hotelbooking.controller;

import com.hotelbooking.model.Hotel;
import com.hotelbooking.model.Room;
import com.hotelbooking.service.HotelService;
import com.hotelbooking.service.RoomService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class RoomController {

    private final RoomService roomService;
    private final HotelService hotelService;

    public RoomController(RoomService roomService, HotelService hotelService) {
        this.roomService = roomService;
        this.hotelService = hotelService;
    }

    @GetMapping("/hotels/{hotelId}/rooms")
    public String list(@PathVariable Long hotelId,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut,
                       Model model) {

        Hotel hotel = hotelService.findById(hotelId);
        java.util.List<Room> rooms;

        boolean hasDates = checkIn != null && checkOut != null && !checkIn.isAfter(checkOut);
        if (hasDates) {
            rooms = roomService.findAvailableRooms(hotelId, checkIn, checkOut);
            model.addAttribute("available", true);
        } else {
            rooms = roomService.findByHotelId(hotelId);
            model.addAttribute("available", false);
        }

        model.addAttribute("hotel", hotel);
        model.addAttribute("rooms", rooms);
        model.addAttribute("checkIn", checkIn);
        model.addAttribute("checkOut", checkOut);
        model.addAttribute("room", new Room());

        return "rooms";
    }

    @PostMapping("/hotels/{hotelId}/rooms")
    @PreAuthorize("hasRole('ADMIN')")
    public String save(@PathVariable Long hotelId, @ModelAttribute Room room) {
        Hotel hotel = hotelService.findById(hotelId);
        room.setHotel(hotel);
        roomService.save(room);
        return "redirect:/hotels/{hotelId}/rooms";
    }

    @GetMapping("/hotels/{hotelId}/rooms/delete/{roomId}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long hotelId, @PathVariable Long roomId) {
        roomService.deleteById(roomId);
        return "redirect:/hotels/{hotelId}/rooms";
    }
}