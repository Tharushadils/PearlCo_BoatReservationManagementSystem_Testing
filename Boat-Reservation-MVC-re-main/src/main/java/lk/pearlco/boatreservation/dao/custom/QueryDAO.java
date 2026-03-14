package lk.pearlco.boatreservation.dao.custom;

import lk.pearlco.boatreservation.dao.SuperDAO;
import lk.pearlco.boatreservation.dto.LiveScheduleDto;
import lk.pearlco.boatreservation.entity.CustomEntity;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Map;

public interface QueryDAO extends SuperDAO {

    int getCustomerCount() throws Exception;
    int getReservationCount() throws Exception;
    double getTodayIncome() throws Exception;


    ArrayList<CustomEntity> getReservationDetails() throws SQLException, ClassNotFoundException;


    ArrayList<LiveScheduleDto> getTodayLiveSchedule() throws Exception;

    Map<String, Integer> getReservationTrends() throws Exception;
}