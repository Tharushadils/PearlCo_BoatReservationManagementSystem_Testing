package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.ReservationBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.ReservationDAO;
import lk.pearlco.boatreservation.dto.ReservationDto;
import lk.pearlco.boatreservation.entity.Reservation;
import java.util.ArrayList;
import java.util.List;

public class ReservationBOImpl implements ReservationBO {

    private final ReservationDAO reservationDAO = (ReservationDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.RESERVATION);

    @Override
    public boolean saveReservation(ReservationDto dto) throws Exception {

        if (reservationDAO.isSlotBooked(dto.getSlotId(), dto.getResDate())) {
            throw new Exception("This maritime slot is already occupied for the selected date.");
        }


        return reservationDAO.save(new Reservation(
                dto.getResId(), dto.getCustomerId(), dto.getSlotId(), dto.getResDate(), dto.getStatus()
        ));
    }

    @Override
    public String getNextReservationId() throws Exception {
        return reservationDAO.getNextId();
    }

    @Override
    public ArrayList<ReservationDto> getAllReservations() throws Exception {
        List<Reservation> entities = reservationDAO.getAll();
        ArrayList<ReservationDto> dtos = new ArrayList<>();
        for (Reservation r : entities) {

            dtos.add(new ReservationDto(
                    r.getResId(),
                    r.getCustomerId(),
                    r.getSlotId(),
                    r.getResDate(),
                    r.getStatus(),
                    0.0
            ));
        }
        return dtos;
    }
}