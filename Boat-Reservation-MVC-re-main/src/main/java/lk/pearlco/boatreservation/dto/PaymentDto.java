package lk.pearlco.boatreservation.dto;

import java.time.LocalDate;

public class PaymentDto {
    private String payId;
    private String resId;
    private double amount;
    private LocalDate payDate;
    private String paymentMethod;
    private String status;
    private LocalDate refundDate;

    public PaymentDto() {}

    public PaymentDto(String payId, String resId, double amount, LocalDate payDate, String paymentMethod, String status) {
        this.payId = payId;
        this.resId = resId;
        this.amount = amount;
        this.payDate = payDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }


    public PaymentDto(String payId, String resId, double amount, LocalDate payDate, String paymentMethod, String status, LocalDate refundDate) {
        this.payId = payId;
        this.resId = resId;
        this.amount = amount;
        this.payDate = payDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.refundDate = refundDate;
    }

    public String getPayId() { return payId; }
    public void setPayId(String payId) { this.payId = payId; }

    public String getResId() { return resId; }
    public void setResId(String resId) { this.resId = resId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDate getPayDate() { return payDate; }
    public void setPayDate(LocalDate payDate) { this.payDate = payDate; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getRefundDate() { return refundDate; }
    public void setRefundDate(LocalDate refundDate) { this.refundDate = refundDate; }
}