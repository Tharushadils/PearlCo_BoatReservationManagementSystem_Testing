package lk.pearlco.boatreservation.dao.custom;

import lk.pearlco.boatreservation.dao.CrudDAO;
import lk.pearlco.boatreservation.entity.TimeSlot;

public interface SlotDAO extends CrudDAO<TimeSlot> {
    boolean updateSlotStatus(String slotId, String status) throws Exception;
}