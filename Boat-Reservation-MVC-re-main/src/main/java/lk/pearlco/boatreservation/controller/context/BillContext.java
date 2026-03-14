package lk.pearlco.boatreservation.controller.context;

import lk.pearlco.boatreservation.dto.OrderDetailDto;
import lk.pearlco.boatreservation.dto.ReservationDto;
import java.util.List;

public class BillContext {
    private ReservationDto reservation;
    private List<OrderDetailDto> orders;
    private double total;

    private static BillContext instance;
    private BillContext() {}

    public static BillContext getInstance() {
        if (instance == null) instance = new BillContext();
        return instance;
    }


    public void setReservation(ReservationDto reservation) {
        this.reservation = reservation;
    }

    public void setOrders(List<OrderDetailDto> orders) {
        this.orders = orders;
    }

    public void setTotal(double total) {
        this.total = total;
    }



    public ReservationDto getReservation() {
        return reservation;
    }

    public List<OrderDetailDto> getOrders() {
        return orders;
    }

    public double getTotal() {
        return total;
    }
}