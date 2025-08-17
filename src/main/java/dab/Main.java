package dab;

import java.time.LocalDateTime;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TimeSlotManager timeSlotManager = new TimeSlotManager();
        AppointmentManager appointmentManager = new AppointmentManager(timeSlotManager);
        Doctor d1 = new Doctor("qwe", DoctorDesignationType.CARDIOLOGIST, timeSlotManager, appointmentManager );
        Doctor d2 = new Doctor("rty", DoctorDesignationType.GENERAL_PHYSICIAN, timeSlotManager, appointmentManager );

        LocalDateTime from = LocalDateTime.of(2025, 8, 10, 10, 0 , 0);
        LocalDateTime to = LocalDateTime.of(2025, 8, 10, 11, 0 , 0);

        d1.registerSlots(from, to);
        d2.registerSlots(from, to);

        from = LocalDateTime.of(2025, 8, 10, 13, 0 , 0);
        to = LocalDateTime.of(2025, 8, 10, 14, 0 , 0);

        d1.registerSlots(from, to);
        d2.registerSlots(from, to);

        Patient p1 = new Patient("sarah", timeSlotManager, appointmentManager);

        System.out.println("timeslot available for cardio");
        List<TimeSlot> tl = p1.getAllTimeSlot(DoctorDesignationType.CARDIOLOGIST);
        for(TimeSlot t: tl){
            System.out.println(t);
        }

        System.out.println("booking time slot 1");
        p1.bookTimeSlot(0);

        System.out.println("timeslot available for cardio");
        List<TimeSlot> t2 = p1.getAllTimeSlot(DoctorDesignationType.CARDIOLOGIST);
        for(TimeSlot t: t2){
            System.out.println(t);
        }

        System.out.println("get all current appointment for p1");
        List<Appointment> a1 = p1.getAllAppointment();
        for(Appointment a: a1){
            System.out.println(a);
        }

        System.out.println("timeslot available for general");
        List<TimeSlot> t3 = p1.getAllTimeSlot(DoctorDesignationType.GENERAL_PHYSICIAN);
        for(TimeSlot t: t3){
            System.out.println(t);
        }

        System.out.println("booking time slot 3 for general");
        p1.bookTimeSlot(3);


        System.out.println("get all current appointment for p1");
        List<Appointment> a2 = p1.getAllAppointment();
        for(Appointment a: a2){
            System.out.println(a);
        }

    }
}