package dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class BookingRequestDTO {

    private Long roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
	public void setRoomId(Long roomId2) {
		// TODO Auto-generated method stub
		
	}
	public void setCheckIn(LocalDate checkIn2) {
		// TODO Auto-generated method stub
		
	}
	public void setCheckOut(LocalDate checkOut2) {
		// TODO Auto-generated method stub
		
	}
}