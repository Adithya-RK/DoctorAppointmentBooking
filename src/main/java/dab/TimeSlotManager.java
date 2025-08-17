package dab;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Getter
@Setter
public class TimeSlotManager {

    Map<Integer, TimeSlot> timeSlotMap;

    TimeSlotManager(){
        this.timeSlotMap = new HashMap<>();
    }

    public TimeSlot getTimeSlot(Integer id){
        return timeSlotMap.get(id);
    }

    public TimeSlot registerTimeSlot(LocalDateTime from, LocalDateTime to, Doctor doc){

        //check time is within 9 am to 9 pm
        if(from.toLocalTime().isBefore(LocalTime.of(9, 0, 0)) || from.toLocalTime().isAfter(LocalTime.of(17, 0, 0))){
            return null;
        }

        //check if time slot is 1 hour
        if(!from.plusHours(1).isEqual(to)){
            return null;
        }

        //check if for same time slot do we have duplicate
        List<TimeSlot> available = timeSlotMap.values().stream()
                .filter(t -> Objects.equals(t.getDoctor().getDoctorId(), doc.getDoctorId()))
                .toList();

        Optional<TimeSlot> optionalTimeSlot = available.stream().filter(t -> t.getFrom().isEqual(from)).findAny();

        if(optionalTimeSlot.isPresent()){
            return null;
        }
        TimeSlot timeSlot  = new TimeSlot(from, to, doc);
        timeSlotMap.put(timeSlot.getTimeslotId(), timeSlot);
        return timeSlot;
    }

    public List<TimeSlot> getTimeSlots(DoctorDesignationType type){
        //later we can use strategy pattern to order it
        List<TimeSlot> timeSlotList = timeSlotMap.values().stream().toList();
        return timeSlotList.stream()
                .filter(t -> t.getBookingStatus().equals("AVAILABLE"))
                .filter(t -> t.getDoctor().getType() == type)
                .toList();
    }

    public TimeSlot bookTimeSlot(Integer timeSlotId){

        TimeSlot timeSlot = timeSlotMap.get(timeSlotId);

        if(timeSlot != null && timeSlot.getBookingStatus().equals("AVAILABLE")){

            timeSlot.setBookingStatus("UNAVAILABLE");
            return timeSlot;

        }
        return null;
    }

    public TimeSlot freeTimeSlot(Integer timeSlotId){

        TimeSlot timeSlot = timeSlotMap.get(timeSlotId);

        if(timeSlot != null){
            timeSlot.setBookingStatus("AVAILABLE");
        }

        return timeSlot;
    }
}
