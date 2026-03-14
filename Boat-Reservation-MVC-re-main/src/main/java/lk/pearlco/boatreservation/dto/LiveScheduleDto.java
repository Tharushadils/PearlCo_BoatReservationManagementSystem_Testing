package lk.pearlco.boatreservation.dto;

import java.time.LocalDate;

public class LiveScheduleDto {

    private LocalDate date;
    private String timeSlot;

    public LiveScheduleDto() {}

    public LiveScheduleDto(LocalDate date, String timeSlot) {
        this.date = date;
        this.timeSlot = timeSlot;

    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }


}
