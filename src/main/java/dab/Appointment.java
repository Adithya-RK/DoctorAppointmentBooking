package dab;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Appointment {

    private static int id = 0;

    private Integer appointmentId;
    private TimeSlot timeSlot;
    private String status;
    private Patient patient;

    Appointment(TimeSlot timeSlot, Patient patient){
        this.appointmentId = id++;
        this.timeSlot = timeSlot;
        this.status = "BOOKED";
        this.patient = patient;
    }

}
