package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.DashboardBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.QueryDAO;
import lk.pearlco.boatreservation.dto.LiveScheduleDto;

import java.util.ArrayList;
import java.util.Map;

public class DashboardBOImpl implements DashboardBO {

    QueryDAO queryDAO = (QueryDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.QUERY);

    @Override
    public int getCustomerCount() throws Exception {
        return queryDAO.getCustomerCount();
    }

    @Override
    public int getReservationCount() throws Exception {
        return queryDAO.getReservationCount();
    }

    @Override
    public double getTodayIncome() throws Exception {
        return queryDAO.getTodayIncome();
    }

    @Override
    public ArrayList<LiveScheduleDto> getLiveSchedule() throws Exception {

        return queryDAO.getTodayLiveSchedule();
    }

    @Override
    public Map<String, Integer> getReservationTrends() throws Exception {

        return queryDAO.getReservationTrends();
    }
}