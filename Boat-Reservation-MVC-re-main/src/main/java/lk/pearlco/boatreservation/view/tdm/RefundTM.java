package lk.pearlco.boatreservation.view.tdm;

import java.time.LocalDate;

public class RefundTM {
    private String refundId;
    private String payId;
    private LocalDate refundDate;
    private Double amount;

    public RefundTM() {
    }

    public RefundTM(String refundId, String payId, LocalDate refundDate, Double amount) {
        this.refundId = refundId;
        this.payId = payId;
        this.refundDate = refundDate;
        this.amount = amount;
    }

    public String getRefundId() {
        return refundId;
    }

    public void setRefundId(String refundId) {
        this.refundId = refundId;
    }

    public String getPayId() {
        return payId;
    }

    public void setPayId(String payId) {
        this.payId = payId;
    }

    public LocalDate getRefundDate() {
        return refundDate;
    }

    public void setRefundDate(LocalDate refundDate) {
        this.refundDate = refundDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}