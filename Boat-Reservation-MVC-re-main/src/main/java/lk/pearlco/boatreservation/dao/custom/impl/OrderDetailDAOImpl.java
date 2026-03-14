package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.OrderDetailDAO;
import lk.pearlco.boatreservation.entity.OrderDetail;

import java.util.List;

public class OrderDetailDAOImpl implements OrderDetailDAO {

    @Override
    public boolean save(OrderDetail entity) throws Exception {

        return CrudUtil.execute(
                "INSERT INTO order_detail (order_id, souvenir_id, qty, unit_price, total) VALUES (?, ?, ?, ?, ?)",
                entity.getOrderId(),
                entity.getItemCode(),
                entity.getQty(),
                entity.getUnitPrice(),
                (entity.getQty() * entity.getUnitPrice())
        );
    }

    @Override public boolean update(OrderDetail entity) throws Exception { return false; }
    @Override public boolean delete(String id) throws Exception { return false; }
    @Override public List<OrderDetail> getAll() throws Exception { return null; }
    @Override public String getNextId() throws Exception { return null; }
    @Override public OrderDetail search(String id) throws Exception { return null; }
}