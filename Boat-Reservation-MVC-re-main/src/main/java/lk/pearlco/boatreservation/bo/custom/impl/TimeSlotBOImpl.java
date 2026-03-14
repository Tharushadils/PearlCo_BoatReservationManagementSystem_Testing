package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.TimeSlotBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.ReservationDAO;
import lk.pearlco.boatreservation.dao.custom.SlotDAO;
import lk.pearlco.boatreservation.dto.TimeSlotDto;
import lk.pearlco.boatreservation.entity.TimeSlot;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TimeSlotBOImpl implements TimeSlotBO {
    SlotDAO slotDAO = (SlotDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.TIME_SLOT);
    ReservationDAO reservationDAO = (ReservationDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.RESERVATION);

    @Override
    public boolean saveTimeSlot(TimeSlotDto dto) throws Exception {
        return slotDAO.save(new TimeSlot(dto.getSlotId(), dto.getSlotDate(), dto.getStartTime(), dto.getEndTime(), dto.getStatus()));
    }

    @Override
    public boolean updateTimeSlot(TimeSlotDto dto) throws Exception {
        return slotDAO.update(new TimeSlot(dto.getSlotId(), dto.getSlotDate(), dto.getStartTime(), dto.getEndTime(), dto.getStatus()));
    }

    @Override
    public ArrayList<TimeSlotDto> getAllTimeSlots() throws Exception {
        List<TimeSlot> entities = slotDAO.getAll();
        ArrayList<TimeSlotDto> dtos = new ArrayList<>();
        for (TimeSlot e : entities) {
            dtos.add(new TimeSlotDto(e.getSlotId(), e.getSlotDate(), e.getStartTime(), e.getEndTime(), e.getStatus()));
        }
        return dtos;
    }

    @Override
    public String getNextTimeSlotId() throws Exception { return slotDAO.getNextId(); }

    @Override
    public boolean updateStatus(String id, String status) throws Exception { return slotDAO.updateSlotStatus(id, status); }

    @Override
    public boolean checkAvailability(String slotId, LocalDate date) throws Exception {

        return !reservationDAO.isSlotBooked(slotId, date);
    }
}