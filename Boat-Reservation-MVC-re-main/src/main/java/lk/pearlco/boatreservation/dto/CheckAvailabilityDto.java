package lk.pearlco.boatreservation.dto;

import java.time.LocalDate;

public class CheckAvailabilityDto {
    private LocalDate date;
    private String slotId;

    public CheckAvailabilityDto() {}

    public CheckAvailabilityDto(LocalDate date, String slotId) {
        this.date = date;
        this.slotId = slotId;
    }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }
}