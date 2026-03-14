package lk.pearlco.boatreservation.entity;

import java.time.LocalDate;

public class Reservation {
    private String resId;
    private String customerId;
    private String slotId;
    private LocalDate resDate;
    private String status;

    public Reservation() {}

    public Reservation(String resId, String customerId, String slotId, LocalDate resDate, String status) {
        this.resId = resId;
        this.customerId = customerId;
        this.slotId = slotId;
        this.resDate = resDate;
        this.status = status;
    }

    public String getResId() { return resId; }
    public String getCustomerId() { return customerId; }
    public String getSlotId() { return slotId; }
    public LocalDate getResDate() { return resDate; }
    public String getStatus() { return status; }
}