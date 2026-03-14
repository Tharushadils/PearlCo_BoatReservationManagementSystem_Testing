package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.PaymentDto;
import java.util.ArrayList;
import java.util.List;

public interface PaymentBO extends SuperBO {
    boolean savePayment(PaymentDto dto) throws Exception;
    String processRefund(String payId) throws Exception;
    List<PaymentDto> getAllPayments() throws Exception;
    String getNextPaymentId() throws Exception;
    void generatePaymentReceipt(String payId) throws Exception;
}