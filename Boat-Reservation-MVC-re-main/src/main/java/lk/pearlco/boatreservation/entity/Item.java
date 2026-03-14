package lk.pearlco.boatreservation.entity;

public class Item {
    private String itemId;
    private String itemName;
    private String category;
    private int qty;
    private double unitPrice;

    public Item() {}

    public Item(String itemId, String itemName, String category, int qty, double unitPrice) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
}