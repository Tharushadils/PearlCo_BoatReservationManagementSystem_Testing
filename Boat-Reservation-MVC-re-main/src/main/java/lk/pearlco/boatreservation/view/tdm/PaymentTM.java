package lk.pearlco.boatreservation.view.tdm;

import java.time.LocalDate;

public class PaymentTM {
    private String payId;
    private String resId;
    private Double amount;
    private LocalDate payDate;
    private String paymentMethod;
    private String status;

    public PaymentTM() {
    }

    public PaymentTM(String payId, String resId, Double amount, LocalDate payDate, String paymentMethod, String status) {
        this.payId = payId;
        this.resId = resId;
        this.amount = amount;
        this.payDate = payDate;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public String getPayId() {
        return payId;
    }

    public void setPayId(String payId) {
        this.payId = payId;
    }

    public String getResId() {
        return resId;
    }

    public void setResId(String resId) {
        this.resId = resId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getPayDate() {
        return payDate;
    }

    public void setPayDate(LocalDate payDate) {
        this.payDate = payDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
