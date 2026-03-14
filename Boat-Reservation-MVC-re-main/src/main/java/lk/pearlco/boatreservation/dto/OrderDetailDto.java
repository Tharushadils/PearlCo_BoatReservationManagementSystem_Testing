package lk.pearlco.boatreservation.dto;

import java.io.Serializable;

public class OrderDetailDto implements Serializable {
    private String orderId;
    private String itemId;
    private String itemName;
    private int qty;
    private double unitPrice;
    private double total;

    public OrderDetailDto() {}


    public OrderDetailDto(String orderId, String itemId, String itemName, int qty, double unitPrice, double total) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.itemName = itemName;
        this.qty = qty;
        this.unitPrice = unitPrice;
        this.total = total;
    }


    public String getSouvenirName() {
        return itemName;
    }

    public void setSouvenirName(String souvenirName) {
        this.itemName = souvenirName;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}