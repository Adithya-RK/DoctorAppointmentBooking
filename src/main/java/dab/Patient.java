package dab;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Setter
@Getter
@ToString
public class Patient {

    private static int id = 0;

    private Integer patientId;
    private String name;
    private AppointmentManager appointmentManager;
    private TimeSlotManager timeSlotManager;

    Patient(String name, TimeSlotManager timeSlotManager, AppointmentManager appointmentManager){
        this.patientId  = id++;
        this.name = name;
        this.timeSlotManager = timeSlotManager;
        this.appointmentManager = appointmentManager;
    }

    public List<TimeSlot> getAllTimeSlot(DoctorDesignationType type){

        return timeSlotManager.getTimeSlots(type);
    }

    public Appointment bookTimeSlot(Integer timeSlotId){

        return appointmentManager.createAppointment(this, timeSlotId);
    }

    public void cancelAppointment(Integer appointmentId){
        appointmentManager.cancelAppointment(appointmentId);
    }

    public List<Appointment> getAllAppointment(){
        return appointmentManager.getAllAppointment(this);
    }



}
