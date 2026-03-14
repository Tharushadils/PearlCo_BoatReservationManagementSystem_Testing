package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.LiveScheduleDto;
import java.util.ArrayList;
import java.util.Map;

public interface DashboardBO extends SuperBO {

    int getCustomerCount() throws Exception;
    int getReservationCount() throws Exception;
    double getTodayIncome() throws Exception;

    ArrayList<LiveScheduleDto> getLiveSchedule() throws Exception;

    Map<String, Integer> getReservationTrends() throws Exception;
}