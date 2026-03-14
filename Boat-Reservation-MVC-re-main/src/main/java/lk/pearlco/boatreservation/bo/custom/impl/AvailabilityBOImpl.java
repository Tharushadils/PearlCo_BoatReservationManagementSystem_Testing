package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.AvailabilityBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.SlotDAO;
import lk.pearlco.boatreservation.dto.TimeSlotDto;
import lk.pearlco.boatreservation.entity.TimeSlot;
import java.util.ArrayList;
import java.util.List;

public class AvailabilityBOImpl implements AvailabilityBO {

    private final SlotDAO slotDAO = (SlotDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.TIME_SLOT);

    @Override
    public ArrayList<TimeSlotDto> getAllTimeSlots() throws Exception {
        List<TimeSlot> entities = slotDAO.getAll();
        ArrayList<TimeSlotDto> dtos = new ArrayList<>();

        for (TimeSlot s : entities) {
            if ("Active".equalsIgnoreCase(s.getStatus())) {
                dtos.add(new TimeSlotDto(
                        s.getSlotId(),
                        s.getSlotDate(),
                        s.getStartTime(),
                        s.getEndTime(),
                        s.getStatus()
                ));
            }
            System.out.println("BO: Filtered to " + dtos.size() + " active slots");
        }
        return dtos;
    }
}