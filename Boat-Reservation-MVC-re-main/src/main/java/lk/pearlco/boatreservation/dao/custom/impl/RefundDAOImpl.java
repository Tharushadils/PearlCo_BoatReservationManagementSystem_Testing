package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.RefundDAO;
import lk.pearlco.boatreservation.entity.Refund;

import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RefundDAOImpl implements RefundDAO {

    @Override
    public boolean insertRefund(String refundId, String payId, Date refundDate) throws Exception {
        return CrudUtil.execute("INSERT INTO refund (refund_id, pay_id, refund_date) VALUES (?, ?, ?)",
                refundId, payId, refundDate);
    }

    @Override
    public String getNextId() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT refund_id FROM refund ORDER BY refund_id DESC LIMIT 1");
        if (rst.next()) {
            int num = Integer.parseInt(rst.getString(1).substring(1)) + 1;
            return String.format("R%03d", num);
        }
        return "R001";
    }


    @Override
    public boolean save(Refund entity) throws Exception {
        return false;
    }

    @Override
    public boolean update(Refund entity) throws Exception {
        return false;
    }

    @Override
    public boolean delete(String id) throws Exception {
        return false;
    }

    @Override
    public List<Refund> getAll() throws Exception {
        return new ArrayList<>();
    }

    @Override
    public Refund search(String id) throws Exception {
        return null;
    }
}