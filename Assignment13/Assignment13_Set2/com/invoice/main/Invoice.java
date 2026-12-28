
package com.invoice.main;

import java.util.List;

public class Invoice {


    private static int invoiceCounter;

    static {
        invoiceCounter = 1000;
        System.out.println("Invoice system initialized");
    }

    public static final double TAX_RATE = 0.18;

    private final int invoiceNumber;

    private String customerName;
    private List<InvoiceLine> items;

    public Invoice(String customerName,
                   List<InvoiceLine> items) {

        invoiceNumber = ++invoiceCounter;

        this.customerName = customerName;
        this.items = items;
    }

    public int getInvoiceNumber() {
        return invoiceNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<InvoiceLine> getItems() {
        return items;
    }

    public double calculateSubtotal() {

        double total = 0;

        for (InvoiceLine item : items) {
            total += item.getAmount();
        }

        return total;
    }

    public double calculateTax() {
        return calculateSubtotal() * TAX_RATE;
    }

    public double calculateTotal() {
        return calculateSubtotal() + calculateTax();
    }

    public final void showTaxRate() {
        System.out.println("Tax rate: " + TAX_RATE * 100 + "%");
    }

    @Override
    public String toString() {

        return "Invoice{" +
                "invoiceNumber=" + invoiceNumber +
                ", customerName='" + customerName + '\'' +
                ", itemCount=" + items.size() +
                ", total=" + calculateTotal() +
                '}';
    }
}
