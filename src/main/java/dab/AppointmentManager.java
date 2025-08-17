package dab;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Setter
@Getter
public class AppointmentManager {

    List<Appointment> appointmentList;
    TimeSlotManager timeSlotManager;

    AppointmentManager(TimeSlotManager timeSlotManager){
        this.appointmentList = new ArrayList<>();
        this.timeSlotManager = timeSlotManager;

    }

    public Appointment createAppointment(Patient patient, Integer timeSlotId){

        TimeSlot timeSlot = timeSlotManager.getTimeSlot(timeSlotId);
        // check if patient has booked any timeslot with same start time
        Optional<Appointment> alreadyBooked= appointmentList.stream()
                .filter(a -> a.getPatient().getPatientId() == patient.getPatientId())
                .filter(a -> a.getTimeSlot().getFrom().isEqual(timeSlot.getFrom()))
                .findFirst();
        if(alreadyBooked.isPresent()){
            return null;
        }

        // than create a new appointment and make that timeslot unavailable
        Appointment appointment = new Appointment(timeSlot, patient);
        appointmentList.add(appointment);
        timeSlotManager.bookTimeSlot(timeSlotId);
        return appointment;
    }

    public void cancelAppointment(Integer appointmentId){
        //optional

    }

    public List<Appointment> getAllAppointment(Patient patient){
        // get all appointment
        return appointmentList.stream()
                .filter(a -> a.getPatient().getPatientId() == patient.getPatientId())
                .collect(Collectors.toList());
    }

    public List<Appointment> getAllAppointment(Doctor doctor){
        // get all appointment
        return appointmentList.stream()
                .filter(a -> a.getTimeSlot().getDoctor().getDoctorId() == doctor.getDoctorId())
                .collect(Collectors.toList());
    }
}
