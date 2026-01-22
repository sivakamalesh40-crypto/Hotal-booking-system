package serviceimpl;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import dto.BookingRequestDTO;
import model.Room;
import service.BookingService;
import service.RoomService;

@Controller
public class BookingServiceImpl {

    private final BookingService bookingService;
    private final RoomService roomService;

    public BookingServiceImpl(BookingService bookingService, RoomService roomService) {
        this.bookingService = bookingService;
        this.roomService = roomService;
    }

    @GetMapping("/bookings/new")
    public String showConfirmForm(@RequestParam Long roomId,
                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut,
                                  Model model) {

        Room room = roomService.findById(roomId);
        long days = ChronoUnit.DAYS.between(checkIn, checkOut);
        double totalPrice = days * room.getPrice();

        model.addAttribute("room", room);
        model.addAttribute("checkIn", checkIn);
        model.addAttribute("checkOut", checkOut);
        model.addAttribute("days", days);
        model.addAttribute("totalPrice", totalPrice);

        BookingRequestDTO dto = new BookingRequestDTO();
        dto.setRoomId(roomId);
        dto.setCheckIn(checkIn);
        dto.setCheckOut(checkOut);
        model.addAttribute("bookingRequest", dto);

        return "booking";
    }

    @PostMapping("/bookings")
    public String create(@ModelAttribute BookingRequestDTO dto, Authentication authentication) {
        bookingService.create(dto, authentication.getName());
        return "redirect:/hotels";
    }
}