package lk.pearlco.boatreservation.dao.custom;

import lk.pearlco.boatreservation.dao.CrudDAO;
import lk.pearlco.boatreservation.entity.Refund;
import java.sql.Date;

public interface RefundDAO extends CrudDAO<Refund> {
    boolean insertRefund(String refundId, String payId, Date refundDate) throws Exception;
}