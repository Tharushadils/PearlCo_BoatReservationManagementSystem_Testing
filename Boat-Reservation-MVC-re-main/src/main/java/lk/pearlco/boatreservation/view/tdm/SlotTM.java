package lk.pearlco.boatreservation.view.tdm;

import java.time.LocalDate;
import java.time.LocalTime;

public class SlotTM {
    private String slotId;
    private LocalDate slotDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status;

    public SlotTM(String slotId, LocalDate slotDate, LocalTime startTime, LocalTime endTime, String status) {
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