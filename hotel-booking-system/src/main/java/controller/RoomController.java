package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import model.Room;
import service.HotelService;
import service.RoomService;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @Autowired
    private HotelService hotelService;

    @GetMapping("/{hotelId}")
    public String viewRooms(@PathVariable Long hotelId, Model model) {
        model.addAttribute("rooms", roomService.getRoomsByHotel(hotelId));
        model.addAttribute("hotelId", hotelId);
        return "rooms";
    }

    @GetMapping("/add/{hotelId}")
    public String addRoomForm(@PathVariable Long hotelId, Model model) {
        Room room = new Room();
        room.setHotel(hotelService.getHotelById(hotelId));
        model.addAttribute("room", room);
        return "add-room";
    }

    @PostMapping("/save")
    public String saveRoom(@ModelAttribute Room room) {
        roomService.save(room);
        return "redirect:/hotels";
    }
}
