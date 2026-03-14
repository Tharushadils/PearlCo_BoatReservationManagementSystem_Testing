package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.RefundBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.*;
import lk.pearlco.boatreservation.db.DBConnection;
import lk.pearlco.boatreservation.dto.PaymentDto;
import lk.pearlco.boatreservation.entity.Payment;
import lk.pearlco.boatreservation.entity.Refund;
import java.sql.Connection;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class RefundBOImpl implements RefundBO {
    private final RefundDAO refundDAO = (RefundDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.REFUND);
    private final PaymentDAO paymentDAO = (PaymentDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.PAYMENT);

    @Override
    public boolean refundPayment(String payId) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();
        connection.setAutoCommit(false);

        try {
            String refundId = refundDAO.getNextId();
            Date today = Date.valueOf(java.time.LocalDate.now());


            boolean isRefundSaved = refundDAO.insertRefund(refundId, payId, today);
            if (!isRefundSaved) {
                connection.rollback();
                return false;
            }


            boolean isPaymentUpdated = paymentDAO.updateStatus(payId, "Refunded");
            if (!isPaymentUpdated) {
                connection.rollback();
                return false;
            }

            connection.commit();
            return true;
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public List<PaymentDto> getRefundedPayments() throws Exception {
        List<Payment> entities = paymentDAO.getAll();
        List<PaymentDto> dtos = new ArrayList<>();
        for (Payment p : entities) {
            if ("Refunded".equals(p.getStatus())) {
                dtos.add(new PaymentDto(p.getPayId(), p.getResId(), p.getAmount(), p.getPayDate(), p.getPaymentMethod(), p.getStatus()));
            }
        }
        return dtos;
    }

    @Override
    public PaymentDto getPaymentById(String payId) throws Exception {
        Payment p = paymentDAO.search(payId);
        if (p == null) return null;
        return new PaymentDto(p.getPayId(), p.getResId(), p.getAmount(), p.getPayDate(), p.getPaymentMethod(), p.getStatus());
    }
}