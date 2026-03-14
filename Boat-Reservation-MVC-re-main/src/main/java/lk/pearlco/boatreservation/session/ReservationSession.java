package lk.pearlco.boatreservation.session;

import java.time.LocalDate;
import lk.pearlco.boatreservation.dto.TimeSlotDto;

public class ReservationSession {

    public static LocalDate departureDate;
    public static TimeSlotDto selectedSlot;
    public static int passengerCount;

    public static void clear() {
        departureDate = null;
        selectedSlot = null;
        passengerCount = 0;
    }
}