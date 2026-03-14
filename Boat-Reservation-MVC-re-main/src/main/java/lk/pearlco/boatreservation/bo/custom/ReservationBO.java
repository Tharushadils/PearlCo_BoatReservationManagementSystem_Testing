package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.ReservationDto;
import java.util.ArrayList;

public interface ReservationBO extends SuperBO {
    boolean saveReservation(ReservationDto dto) throws Exception;
    String getNextReservationId() throws Exception;
    ArrayList<ReservationDto> getAllReservations() throws Exception;
}