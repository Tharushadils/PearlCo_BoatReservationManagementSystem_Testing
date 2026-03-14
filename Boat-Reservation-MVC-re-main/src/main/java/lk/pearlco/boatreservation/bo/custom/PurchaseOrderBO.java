package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.OrderDto;

public interface PurchaseOrderBO extends SuperBO {
    boolean placeOrder(OrderDto dto) throws Exception;
    String getNextOrderId() throws Exception;
}