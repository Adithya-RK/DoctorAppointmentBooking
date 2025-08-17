package dab;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Setter
@Getter
@ToString
public class TimeSlot {

    private static Integer id = 0;

    private Integer timeslotId;
    private LocalDateTime from;
    private LocalDateTime to;
    private String bookingStatus;
    private Doctor doctor;

    TimeSlot(LocalDateTime from , LocalDateTime to, Doctor doc){
        this.timeslotId = id++;
        this.from = from;
        this.to = to;
        this.doctor = doc;
        this.bookingStatus = "AVAILABLE";
    }

}
