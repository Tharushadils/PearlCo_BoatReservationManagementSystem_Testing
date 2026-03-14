package lk.pearlco.boatreservation.view.tdm;

public class StockTM {
    private String itemId;
    private String itemName;
    private String category;
    private double unitPrice;
    private int qtyOnHandlers;
    private String status;

    public StockTM() {}

    public StockTM(String itemId, String itemName, String category, double unitPrice, int qtyOnHandlers, String status) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.qtyOnHandlers = qtyOnHandlers;
        this.status = status;
    }


    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public double getUnitPrice() { return unitPrice; }
    public int getQtyOnHandlers() { return qtyOnHandlers; }
    public String getStatus() { return status; }


    public void setItemId(String itemId) { this.itemId = itemId; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setCategory(String category) { this.category = category; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public void setQtyOnHandlers(int qtyOnHandlers) { this.qtyOnHandlers = qtyOnHandlers; }
    public void setStatus(String status) { this.status = status; }
}