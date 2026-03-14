package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.SlotDAO;
import lk.pearlco.boatreservation.entity.TimeSlot;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Time;
import java.util.ArrayList;

public class SlotDAOImpl implements SlotDAO {
    @Override
    public boolean save(TimeSlot entity) throws Exception {
        return CrudUtil.execute("INSERT INTO time_slot (slot_id, slot_date, start_time, end_time, status) VALUES(?,?,?,?,?)",
                entity.getSlotId(),
                Date.valueOf(entity.getSlotDate()),
                Time.valueOf(entity.getStartTime()),
                Time.valueOf(entity.getEndTime()),
                entity.getStatus());
    }

    @Override
    public boolean update(TimeSlot entity) throws Exception {
        return CrudUtil.execute("UPDATE time_slot SET slot_date=?, start_time=?, end_time=?, status=? WHERE slot_id=?",
                Date.valueOf(entity.getSlotDate()),
                Time.valueOf(entity.getStartTime()),
                Time.valueOf(entity.getEndTime()),
                entity.getStatus(),
                entity.getSlotId());
    }

    @Override
    public ArrayList<TimeSlot> getAll() throws Exception {

        ResultSet rst = CrudUtil.execute("SELECT * FROM time_slot");
        ArrayList<TimeSlot> list = new ArrayList<>();

        while (rst.next()) {

            String id = rst.getString("slot_id");
            Date sqlDate = rst.getDate("slot_date");
            Time sqlStart = rst.getTime("start_time");
            Time sqlEnd = rst.getTime("end_time");
            String status = rst.getString("status");



                list.add(new TimeSlot(
                        id,
                        sqlDate != null ? sqlDate.toLocalDate() : null,
                        sqlStart.toLocalTime(),
                        sqlEnd.toLocalTime(),
                        status
                ));

        }

        System.out.println("DAO: Found " + list.size() + " slots in DB");

        return list;
    }

    @Override
    public String getNextId() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT slot_id FROM time_slot ORDER BY slot_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);

            int idNum = Integer.parseInt(lastId.replaceAll("[\\D]", "")) + 1;
            return String.format("TS%03d", idNum);
        }
        return "TS001";
    }

    @Override
    public boolean updateSlotStatus(String slotId, String status) throws Exception {
        return CrudUtil.execute("UPDATE time_slot SET status=? WHERE slot_id=?", status, slotId);
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.execute("DELETE FROM time_slot WHERE slot_id=?", id);
    }

    @Override
    public TimeSlot search(String id) throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM time_slot WHERE slot_id=?", id);
        if (rst.next()) {
            return new TimeSlot(
                    rst.getString("slot_id"),
                    rst.getDate("slot_date").toLocalDate(),
                    rst.getTime("start_time").toLocalTime(),
                    rst.getTime("end_time").toLocalTime(),
                    rst.getString("status")
            );
        }
        return null;
    }
}