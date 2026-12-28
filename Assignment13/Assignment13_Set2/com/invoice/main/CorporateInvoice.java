
package com.invoice.main;

import java.util.List;

public class CorporateInvoice extends Invoice {

    private String companyName;

    public CorporateInvoice(String companyName,
                            List<InvoiceLine> items) {

        super(companyName, items);

        this.companyName = companyName;
    }

    public void printCorporateFormat() {

        System.out.println("CORPORATE CUSTOMER INVOICE");
        System.out.println("Company: " + companyName);
        System.out.println("Invoice No: " + getInvoiceNumber());
        System.out.println("Subtotal: ₹"
                + String.format("%.2f", calculateSubtotal()));

        System.out.println("Tax: ₹"
                + String.format("%.2f", calculateTax()));

        System.out.println("Grand Total: ₹"
                + String.format("%.2f", calculateTotal()));
    }
}
