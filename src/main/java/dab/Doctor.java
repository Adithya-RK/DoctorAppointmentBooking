package dab;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class Doctor {

    private static int id = 0;

    private Integer doctorId;
    private String doctorName;
    private DoctorDesignationType type;
    private TimeSlotManager timeSlotManager;
    private AppointmentManager appointmentManager;

    Doctor(String name, DoctorDesignationType type, TimeSlotManager timeSlotManager, AppointmentManager appointmentManager){
        this.doctorId = id++;
        this.doctorName = name;
        this.type = type;
        this.timeSlotManager = timeSlotManager;
        this.appointmentManager = appointmentManager;
    }

    public TimeSlot registerSlots(LocalDateTime from, LocalDateTime to){
        return timeSlotManager.registerTimeSlot(from, to, this);
    }

}
