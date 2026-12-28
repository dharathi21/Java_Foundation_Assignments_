
package com.invoice.main;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("\nTASK 1: PERFORMANCE COMPARISON");

        List<InvoiceLine> items = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
            items.add(new InvoiceLine(
                    i,
                    "Product " + i,
                    2,
                    100.0
            ));
        }

        long start = System.nanoTime();
        String stringResult =
                InvoiceGenerator.usingString(items);

        long stringTime = System.nanoTime() - start;


        start = System.nanoTime();

        String builderResult =
                InvoiceGenerator.usingStringBuilder(items);

        long builderTime = System.nanoTime() - start;

        start = System.nanoTime();

        long bufferTime = System.nanoTime() - start;

        System.out.println("Method             Time (ms)");

        System.out.printf("String             %.3f%n",
                stringTime / 1_000_000.0);

        System.out.printf("StringBuilder      %.3f%n",
                builderTime / 1_000_000.0);

        System.out.printf("StringBuffer       %.3f%n",
                bufferTime / 1_000_000.0);

        System.out.println("Total line items: "
                + items.size());


        System.out.println("\nTASK 2: INVOICE FORMATTING");

        List<InvoiceLine> sampleItems = List.of(
                new InvoiceLine(1, "Laptop", 2, 45000),
                new InvoiceLine(2, "Mouse", 3, 500),
                new InvoiceLine(3, "Keyboard", 1, 1500)
        );

        Invoice invoice =
                new Invoice("Dharathi", sampleItems);


        System.out.println("\nSTRING.FORMAT");

        String formatted = String.format(
                "Invoice No: %d%nCustomer: %s%nSubtotal: ₹%.2f%nTax: ₹%.2f%nTotal: ₹%.2f",
                invoice.getInvoiceNumber(),
                invoice.getCustomerName(),
                invoice.calculateSubtotal(),
                invoice.calculateTax(),
                invoice.calculateTotal()
        );

        System.out.println(formatted);


        System.out.println("\nTEXT BLOCK TEMPLATE");

        String template = """
                
                         CUSTOMER INVOICE
               
                Invoice Number : %d
                Customer Name  : %s
                Subtotal       : ₹%.2f
                Tax (18%%)      : ₹%.2f
                Grand Total    : ₹%.2f
                
                """;

        String textBlock = String.format(
                template,
                invoice.getInvoiceNumber(),
                invoice.getCustomerName(),
                invoice.calculateSubtotal(),
                invoice.calculateTax(),
                invoice.calculateTotal()
        );

        System.out.println(textBlock);

        System.out.println("ALIGNED INVOICE ITEMS");

        System.out.printf(
                "%-5s %-15s %8s %12s %12s%n",
                "ID", "Product", "Quantity",
                "Price", "Amount"
        );



        for (InvoiceLine item : sampleItems) {

            System.out.printf(
                    "%-5d %-15s %8d ₹%10.2f ₹%10.2f%n",
                    item.getItemId(),
                    item.getItemName(),
                    item.getQuantity(),
                    item.getPrice(),
                    item.getAmount()
            );
        }

        System.out.println("\nTASK 3: TOSTRING AND LOGGING");

        InvoiceLine line = sampleItems.get(0);

        System.out.println("Invoice Line: " + line);

        System.out.println("Invoice Details: " + invoice);

        System.out.println("INFO: Invoice generated: " + invoice);


        System.out.println("\nTASK 4: STATIC AND FINAL");

        invoice.showTaxRate();

        Invoice invoice2 =
                new Invoice("Ravi", sampleItems);

        System.out.println(
                "First invoice number: "
                        + invoice.getInvoiceNumber()
        );

        System.out.println(
                "Second invoice number: "
                        + invoice2.getInvoiceNumber()
        );


        System.out.println("\nTASK 5: INSTANCEOF");

        Invoice retail =
                new RetailInvoice("Anu", sampleItems);

        Invoice corporate =
                new CorporateInvoice("ABC Technologies",
                        sampleItems);

        if (retail instanceof RetailInvoice r) {

            r.printRetailFormat();
        }
        if (corporate instanceof CorporateInvoice c) {

            c.printCorporateFormat();
        }
    }
}
