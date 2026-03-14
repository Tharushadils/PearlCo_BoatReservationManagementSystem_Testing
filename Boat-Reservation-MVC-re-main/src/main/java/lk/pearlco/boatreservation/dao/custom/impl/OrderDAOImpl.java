package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.OrderDAO;
import lk.pearlco.boatreservation.entity.Order;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public boolean save(Order entity) throws Exception {
        return CrudUtil.execute("INSERT INTO orders VALUES(?,?,?)",
                entity.getOrderId(), entity.getDate(), entity.getCustomerId());
    }

    @Override
    public String getNextId() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT order_id FROM orders ORDER BY order_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int id = Integer.parseInt(lastId.replaceAll("[^0-9]", "")) + 1;
            return String.format("OID%03d", id);
        }
        return "OID001";
    }

    @Override
    public boolean update(Order entity) throws Exception {

        return false;
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.execute("DELETE FROM orders WHERE order_id=?", id);
    }

    @Override
    public List<Order> getAll() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM orders");
        List<Order> orders = new ArrayList<>();
        while (rst.next()) {
            orders.add(new Order(
                    rst.getString(1),
                    rst.getDate(2).toLocalDate(),
                    rst.getString(3)
            ));
        }
        return orders;
    }

    @Override
    public Order search(String id) throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM orders WHERE order_id=?", id);
        if (rst.next()) {
            return new Order(
                    rst.getString(1),
                    rst.getDate(2).toLocalDate(),
                    rst.getString(3)
            );
        }
        return null;
    }
}