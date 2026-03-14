package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.PaymentBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.*;
import lk.pearlco.boatreservation.db.DBConnection;
import lk.pearlco.boatreservation.dto.PaymentDto;
import lk.pearlco.boatreservation.entity.Payment;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentBOImpl implements PaymentBO {

    private final PaymentDAO paymentDAO = (PaymentDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.PAYMENT);
    private final RefundDAO refundDAO = (RefundDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.REFUND);

    @Override
    public boolean savePayment(PaymentDto dto) throws Exception {
        if (dto.getAmount() <= 0) {
            throw new Exception("Amount must be greater than 0");
        }

        Payment payment = new Payment(
                dto.getPayId(),
                dto.getResId(),
                dto.getAmount(),
                dto.getPayDate(),
                dto.getPaymentMethod(),
                dto.getStatus()
        );

        return paymentDAO.save(payment);
    }

    @Override
    public String processRefund(String payId) throws Exception {
        Connection connection = DBConnection.getInstance().getConnection();
        connection.setAutoCommit(false);

        try {
            String refundId = refundDAO.getNextId();
            java.sql.Date today = java.sql.Date.valueOf(java.time.LocalDate.now());

            boolean refundInserted = refundDAO.insertRefund(refundId, payId, today);
            boolean statusUpdated = paymentDAO.updateStatus(payId, "Refunded");

            if (refundInserted && statusUpdated) {
                connection.commit();
                return refundId;
            } else {
                connection.rollback();
                return null;
            }
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    @Override
    public List<PaymentDto> getAllPayments() throws Exception {
        List<Payment> entities = paymentDAO.getAll();
        List<PaymentDto> dtos = new ArrayList<>();

        for (Payment p : entities) {
            dtos.add(new PaymentDto(
                    p.getPayId(),
                    p.getResId(),
                    p.getAmount(),
                    p.getPayDate(),
                    p.getPaymentMethod(),
                    p.getStatus()
            ));
        }
        return dtos;
    }

    @Override
    public String getNextPaymentId() throws Exception {
        return paymentDAO.getNextId();
    }

    @Override
    public void generatePaymentReceipt(String payId) throws Exception {
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("P_PAY_ID", payId);

        Connection connection = DBConnection.getInstance().getConnection();

        String reportPath = "/lk/pearlco/boatreservation/reports/Cherry.jasper";

        InputStream reportStream = getClass().getResourceAsStream(reportPath);

        if (reportStream == null) {
            reportStream = PaymentBOImpl.class.getClassLoader().getResourceAsStream("/lk/pearlco/boatreservation/reports/Cherry.jasper");
        }

        if (reportStream == null) {
            throw new RuntimeException(
                    "Jasper report file not found in classpath: " + reportPath + "\n" +
                            "Make sure the file is located at:\n" +
                            "src/main/resources/reports/Cherry.jasper"
            );
        }

        try {
            JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, parameters, connection);
            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setTitle("Payment Receipt - " + payId);
            viewer.setVisible(true);
        } finally {
            if (reportStream != null) {
                reportStream.close();
            }
        }
    }
}