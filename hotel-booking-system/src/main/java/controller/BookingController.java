package controller;

import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import model.Booking;
import model.Room;
import model.User;
import service.BookingService;
import service.RoomService;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RoomService roomService;

    @GetMapping("/{roomId}")
    public String bookingForm(@PathVariable Long roomId, Model model) {
        model.addAttribute("room", roomService.getRoomById(roomId));
        model.addAttribute("booking", new Booking());
        return "booking";
    }

    @PostMapping("/confirm")
    public String confirmBooking(
            @ModelAttribute Booking booking,
            @RequestParam Long roomId,
            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");
        Room room = roomService.getRoomById(roomId);

        long days = ChronoUnit.DAYS.between(
                booking.getCheckIn(),
                booking.getCheckOut());

        booking.setUser(user);
        booking.setRoom(room);
        booking.setTotalPrice(days * room.getPrice());

        bookingService.saveBooking(booking);

        return "redirect:/booking/success";
    }

    @GetMapping("/success")
    public String bookingSuccess() {
        return "booking-success";
    }
}
