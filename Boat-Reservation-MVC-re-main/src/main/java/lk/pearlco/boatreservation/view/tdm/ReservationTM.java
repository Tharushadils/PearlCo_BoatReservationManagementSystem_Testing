package lk.pearlco.boatreservation.view.tdm;

import java.time.LocalDate;

public class ReservationTM {
    private String resId;
    private String customerId;
    private String slotId;
    private LocalDate resDate;
    private String status;

    public ReservationTM() {
    }

    public ReservationTM(String resId, String customerId, String slotId, LocalDate resDate, String status) {
        this.resId = resId;
        this.customerId = customerId;
        this.slotId = slotId;
        this.resDate = resDate;
        this.status = status;
    }

    public String getResId() {
        return resId;
    }

    public void setResId(String resId) {
        this.resId = resId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getSlotId() {
        return slotId;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public LocalDate getResDate() {
        return resDate;
    }

    public void setResDate(LocalDate resDate) {
        this.resDate = resDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}