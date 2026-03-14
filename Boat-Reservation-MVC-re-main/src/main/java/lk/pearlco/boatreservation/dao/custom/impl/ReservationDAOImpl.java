package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.ReservationDAO;
import lk.pearlco.boatreservation.entity.Reservation;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ReservationDAOImpl implements ReservationDAO {

    @Override
    public boolean save(Reservation entity) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO reservation VALUES (?,?,?,?,?)",
                entity.getResId(), entity.getCustomerId(), entity.getSlotId(),
                java.sql.Date.valueOf(entity.getResDate()), entity.getStatus());
    }

    @Override
    public boolean isSlotBooked(String slotId, LocalDate date) throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute(
                "SELECT res_id FROM reservation WHERE slot_id = ? AND res_date = ? AND status != 'Cancelled'",
                slotId, java.sql.Date.valueOf(date));
        return rst.next();
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT res_id FROM reservation ORDER BY res_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int idNum = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("R%03d", idNum);
        }
        return "R001";
    }

    @Override
    public ArrayList<Reservation> getAll() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM reservation");
        ArrayList<Reservation> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Reservation(rst.getString(1), rst.getString(2), rst.getString(3),
                    rst.getDate(4).toLocalDate(), rst.getString(5)));
        }
        return list;
    }

    @Override public boolean updateStatus(String id, String status) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE reservation SET status=? WHERE res_id=?", status, id);
    }

    @Override public boolean update(Reservation entity) throws SQLException, ClassNotFoundException { return false; }
    @Override public boolean delete(String id) throws SQLException, ClassNotFoundException { return false; }
    @Override public Reservation search(String id) throws SQLException, ClassNotFoundException { return null; }
}