//package lk.pearlco.boatreservation.dto;
//
//import java.util.Date;
//import java.util.List;
//
//public class OrderDto {
//    private String orderId;
//    private Date date;
//    private String customerId;
//    private List<OrderDetailDto> orderDetails;
//
//    public OrderDto() {
//    }
//
//    public OrderDto(String orderId, Date date, String customerId, List<OrderDetailDto> orderDetails) {
//        this.orderId = orderId;
//        this.date = date;
//        this.customerId = customerId;
//        this.orderDetails = orderDetails;
//    }
//
//    public String getOrderId() { return orderId; }
//    public void setOrderId(String orderId) { this.orderId = orderId; }
//
//    public Date getDate() { return date; }
//    public void setDate(Date date) { this.date = date; }
//
//    public String getCustomerId() { return customerId; }
//    public void setCustomerId(String customerId) { this.customerId = customerId; }
//
//    public List<OrderDetailDto> getOrderDetails() { return orderDetails; }
//    public void setOrderDetails(List<OrderDetailDto> orderDetails) { this.orderDetails = orderDetails; }
//}

package lk.pearlco.boatreservation.dto;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class OrderDto {
    private String orderId;
   private LocalDate date;
    private String customerId;
    private List<OrderDetailDto> orderDetails;

    public OrderDto() {}

    public OrderDto(String orderId, LocalDate date, String customerId, List<OrderDetailDto> orderDetails) {
        this.orderId = orderId;
        this.date = date;
        this.customerId = customerId;
        this.orderDetails = orderDetails;
    }


    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public List<OrderDetailDto> getOrderDetails() { return orderDetails; }
    public void setOrderDetails(List<OrderDetailDto> orderDetails) { this.orderDetails = orderDetails; }
}