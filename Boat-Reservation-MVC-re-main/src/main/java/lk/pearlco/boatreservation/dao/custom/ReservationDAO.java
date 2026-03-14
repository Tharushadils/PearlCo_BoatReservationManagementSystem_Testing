package lk.pearlco.boatreservation.dao.custom;

import lk.pearlco.boatreservation.dao.CrudDAO;
import lk.pearlco.boatreservation.entity.Reservation;
import java.sql.SQLException;
import java.time.LocalDate;

public interface ReservationDAO extends CrudDAO<Reservation> {
    boolean updateStatus(String id, String status) throws SQLException, ClassNotFoundException;
    boolean isSlotBooked(String slotId, LocalDate date) throws SQLException, ClassNotFoundException;
}