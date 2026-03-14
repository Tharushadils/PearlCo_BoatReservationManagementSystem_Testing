package lk.pearlco.boatreservation.entity;

import java.sql.Date;

public class Refund {
    private String refundId;
    private String payId;
    private Date refundDate;


    public Refund() {}


    public Refund(String refundId, String payId, Date refundDate) {
        this.refundId = refundId;
        this.payId = payId;
        this.refundDate = refundDate;
    }

    public String getRefundId() { return refundId; }
    public void setRefundId(String refundId) { this.refundId = refundId; }
    public String getPayId() { return payId; }
    public void setPayId(String payId) { this.payId = payId; }
    public Date getRefundDate() { return refundDate; }
    public void setRefundDate(Date refundDate) { this.refundDate = refundDate; }
}