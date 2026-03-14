package lk.pearlco.boatreservation.entity;

import java.time.LocalDate;
import java.time.LocalTime;

public class TimeSlot {
    private String slotId;
    private LocalDate slotDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status;

    public TimeSlot() {}

    public TimeSlot(String slotId, LocalDate slotDate, LocalTime startTime, LocalTime endTime, String status) {
        this.slotId = slotId;
        this.slotDate = slotDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public String getSlotId() { return slotId; }
    public LocalDate getSlotDate() { return slotDate; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public String getStatus() { return status; }
}