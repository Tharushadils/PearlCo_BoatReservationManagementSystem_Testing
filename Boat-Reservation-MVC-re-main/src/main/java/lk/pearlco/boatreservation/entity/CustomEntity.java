package lk.pearlco.boatreservation.entity;

import java.time.LocalDate;
import java.time.LocalTime;

public class CustomEntity {
    private String resId;
    private String customerName;
    private LocalDate resDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status;

    public CustomEntity() {}


    public CustomEntity(String resId, String customerName, LocalDate resDate, LocalTime startTime, LocalTime endTime, String status) {
        this.resId = resId;
        this.customerName = customerName;
        this.resDate = resDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }


    public String getResId() { return resId; }
    public String getCustomerName() { return customerName; }
    public LocalDate getResDate() { return resDate; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public String getStatus() { return status; }
}