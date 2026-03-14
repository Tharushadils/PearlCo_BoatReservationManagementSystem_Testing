package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.PaymentDAO;
import lk.pearlco.boatreservation.entity.Payment;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public boolean save(Payment entity) throws Exception {
        return CrudUtil.execute(
                "INSERT INTO payment (pay_id, res_id, amount, pay_date, payment_method, status) VALUES (?,?,?,?,?,?)",
                entity.getPayId(),
                entity.getResId(),
                entity.getAmount(),
                entity.getPayDate(),
                entity.getPaymentMethod(),
                entity.getStatus()
        );
    }

    @Override
    public ArrayList<Payment> getAll() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM payment");
        ArrayList<Payment> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Payment(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDouble(3),
                    rst.getDate(4).toLocalDate(),
                    rst.getString(5),
                    rst.getString(6)
            ));
        }
        return list;
    }

    @Override
    public String getNextId() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT pay_id FROM payment ORDER BY pay_id DESC LIMIT 1");
        if (rst.next()) {
            int id = Integer.parseInt(rst.getString(1).substring(1)) + 1;
            return String.format("P%03d", id);
        }
        return "P001";
    }

    @Override
    public boolean updateStatus(String payId, String status) throws Exception {
        return CrudUtil.execute("UPDATE payment SET status = ? WHERE pay_id = ?", status, payId);
    }


    @Override public boolean update(Payment entity) throws Exception { return false; }
    @Override public boolean delete(String id) throws Exception { return false; }

    @Override
    public Payment search(String id) throws Exception {

        ResultSet rst = CrudUtil.execute("SELECT * FROM payment WHERE pay_id = ?", id);

        if (rst.next()) {
            return new Payment(
                    rst.getString(1),               // pay_id
                    rst.getString(2),               // res_id
                    rst.getDouble(3),              // amount
                    rst.getDate(4).toLocalDate(),  // pay_date
                    rst.getString(5),              // payment_method
                    rst.getString(6)               // status
            );
        }
        return null;
    }
}