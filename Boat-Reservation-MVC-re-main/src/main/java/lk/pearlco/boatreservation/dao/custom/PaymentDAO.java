package lk.pearlco.boatreservation.dao.custom;

import lk.pearlco.boatreservation.dao.CrudDAO;
import lk.pearlco.boatreservation.entity.Payment; // Import the Entity


public interface PaymentDAO extends CrudDAO<Payment> {
    boolean updateStatus(String payId, String status) throws Exception;
}