package lk.pearlco.boatreservation.dto;

public class BillItemDto {
    private String description;
    private int qty;
    private double price;

    public BillItemDto(String description, int qty, double price) {
        this.description = description;
        this.qty = qty;
        this.price = price;
    }

    public String getDescription() { return description; }
    public int getQty() { return qty; }
    public double getPrice() { return price; }
}