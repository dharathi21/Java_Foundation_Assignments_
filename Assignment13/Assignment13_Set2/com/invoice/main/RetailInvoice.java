
package com.invoice.main;

import java.util.List;

public class RetailInvoice extends Invoice {

    public RetailInvoice(String customerName,
                         List<InvoiceLine> items) {

        super(customerName, items);
    }

    public void printRetailFormat() {

        System.out.println("RETAIL CUSTOMER INVOICE");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Invoice No: " + getInvoiceNumber());
        System.out.println("Total: ₹"
                + String.format("%.2f", calculateTotal()));
    }
}
