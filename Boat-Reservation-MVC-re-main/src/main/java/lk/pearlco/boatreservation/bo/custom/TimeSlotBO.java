package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.TimeSlotDto;

import java.time.LocalDate;
import java.util.ArrayList;

public interface TimeSlotBO extends SuperBO {
    boolean saveTimeSlot(TimeSlotDto dto) throws Exception;
    boolean updateTimeSlot(TimeSlotDto dto) throws Exception;
    ArrayList<TimeSlotDto> getAllTimeSlots() throws Exception;
    String getNextTimeSlotId() throws Exception;
    boolean updateStatus(String id, String status) throws Exception;


    boolean checkAvailability(String slotId, LocalDate date) throws Exception;
}