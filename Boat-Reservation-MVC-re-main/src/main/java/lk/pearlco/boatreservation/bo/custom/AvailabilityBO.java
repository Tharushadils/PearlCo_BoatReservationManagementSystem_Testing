package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.TimeSlotDto;
import java.util.ArrayList;

public interface AvailabilityBO extends SuperBO {

    ArrayList<TimeSlotDto> getAllTimeSlots() throws Exception;
}