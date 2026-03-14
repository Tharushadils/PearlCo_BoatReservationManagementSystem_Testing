package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.QueryDAO;
import lk.pearlco.boatreservation.dto.LiveScheduleDto;
import lk.pearlco.boatreservation.entity.CustomEntity;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class QueryDAOImpl implements QueryDAO {

    @Override
    public int getCustomerCount() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT COUNT(customer_id) FROM customer");
        return rst.next() ? rst.getInt(1) : 0;
    }

    @Override
    public double getTodayIncome() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT SUM(amount) FROM payment");
        return rst.next() ? rst.getDouble(1) : 0.0;
    }

    @Override
    public int getReservationCount() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT COUNT(res_id) FROM reservation");
        return rst.next() ? rst.getInt(1) : 0;
    }

    @Override
    public ArrayList<LiveScheduleDto> getTodayLiveSchedule() throws Exception {

        String sql = "SELECT r.res_date, s.start_time " +
                "FROM reservation r " +
                "JOIN time_slot s ON r.slot_id = s.slot_id " +
                "WHERE r.res_date = CURDATE() " +
                "ORDER BY s.start_time ASC";

        ResultSet rst = CrudUtil.execute(sql);
        ArrayList<LiveScheduleDto> scheduleList = new ArrayList<>();

        while (rst.next()) {
            scheduleList.add(new LiveScheduleDto(
                    rst.getDate(1).toLocalDate(),
                    rst.getString(2)
            ));
        }
        return scheduleList;
    }

    @Override
    public Map<String, Integer> getReservationTrends() throws Exception {

        String sql = "SELECT res_date, COUNT(res_id) " +
                "FROM reservation " +
                "WHERE res_date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
                "GROUP BY res_date " +
                "ORDER BY res_date ASC";

        ResultSet rst = CrudUtil.execute(sql);
        Map<String, Integer> trends = new LinkedHashMap<>();

        while (rst.next()) {
            trends.put(rst.getString(1), rst.getInt(2));
        }
        return trends;
    }

    @Override
    public ArrayList<CustomEntity> getReservationDetails() throws SQLException, ClassNotFoundException {

        return new ArrayList<>();
    }
}