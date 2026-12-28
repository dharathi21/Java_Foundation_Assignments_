
package com.invoice.main;

public class InvoiceLine {

    private int itemId;
    private String itemName;
    private int quantity;
    private double price;

    public InvoiceLine(int itemId, String itemName,
                       int quantity, double price) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    public double getAmount() {
        return quantity * price;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "InvoiceLine{" +
                "itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", amount=" + getAmount() +
                '}';
    }
}
