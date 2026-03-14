package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.PurchaseOrderBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.*;
import lk.pearlco.boatreservation.db.DBConnection;
import lk.pearlco.boatreservation.dto.OrderDetailDto;
import lk.pearlco.boatreservation.dto.OrderDto;
import lk.pearlco.boatreservation.dto.ReservationDto;
import lk.pearlco.boatreservation.entity.Order;
import lk.pearlco.boatreservation.entity.OrderDetail;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PurchaseOrderBOImpl implements PurchaseOrderBO {

    private final OrderDAO orderDAO = (OrderDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.ORDER);
    private final OrderDetailDAO orderDetailDAO = (OrderDetailDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.ORDER_DETAIL);
    private final ItemDAO itemDAO = (ItemDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.ITEM);

    @Override
    public boolean placeOrder(OrderDto dto) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();


        connection.setAutoCommit(false);

        try {

            boolean isOrderSaved = orderDAO.save(new Order(dto.getOrderId(), dto.getDate(), dto.getCustomerId()));
            if (!isOrderSaved) {
                connection.rollback();
                return false;
            }

            for (OrderDetailDto det : dto.getOrderDetails()) {

                boolean isDetailSaved = orderDetailDAO.save(new OrderDetail(
                        det.getOrderId(), det.getItemId(), det.getQty(), det.getUnitPrice()
                ));
                if (!isDetailSaved) {
                    connection.rollback();
                    return false;
                }


                boolean isStockUpdated = itemDAO.updateStock(det.getItemId(), det.getQty());
                if (!isStockUpdated) {
                    connection.rollback();
                    return false;
                }
            }


            connection.commit();
            return true;

        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public String getNextOrderId() throws Exception {
        return orderDAO.getNextId();
    }

    public double calculateBillTotal(ReservationDto res, List<OrderDetailDto> details) {
        double total = res.getBoatPrice();
        for (OrderDetailDto item : details) {
            total += (item.getUnitPrice() * item.getQty());
        }
        return total;
    }
}