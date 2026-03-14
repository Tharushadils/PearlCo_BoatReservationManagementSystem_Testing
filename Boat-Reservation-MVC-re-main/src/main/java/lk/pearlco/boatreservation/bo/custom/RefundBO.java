package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.PaymentDto;
import lk.pearlco.boatreservation.dto.RefundDto;
import java.util.List;

public interface RefundBO extends SuperBO {
    boolean refundPayment(String payId) throws Exception;
    List<PaymentDto> getRefundedPayments() throws Exception;
    PaymentDto getPaymentById(String payId) throws Exception;
}