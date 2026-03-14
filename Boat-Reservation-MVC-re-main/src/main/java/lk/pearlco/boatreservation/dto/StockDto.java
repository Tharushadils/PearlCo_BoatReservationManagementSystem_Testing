package lk.pearlco.boatreservation.dto;

import java.io.Serializable;

public class StockDto implements Serializable {
    private String itemId;
    private String itemName;
    private String category;
    private double unitPrice;
    private int qtyOnHandlers;
    private String status;

    public StockDto() {}

    public StockDto(String itemId, String itemName, String category, double unitPrice, int qtyOnHandlers, String status) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.qtyOnHandlers = qtyOnHandlers;
        this.status = status;
    }



    public String getSouvenirId() {
        return itemId;
    }

    public String getName() {
        return itemName;
    }

    public double getPrice() {
        return unitPrice;
    }

    public int getQtyOnHand() {
        return qtyOnHandlers;
    }



    public void setSouvenirId(String souvenirId) {
        this.itemId = souvenirId;
    }

    public void setPrice(double price) {
        this.unitPrice = price;
    }

    public void setQtyOnHand(int qty) {
        this.qtyOnHandlers = qty;
    }



    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public int getQtyOnHandlers() { return qtyOnHandlers; }
    public void setQtyOnHandlers(int qtyOnHandlers) { this.qtyOnHandlers = qtyOnHandlers; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}