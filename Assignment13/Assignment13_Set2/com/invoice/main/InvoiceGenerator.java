
package com.invoice.main;

import java.util.List;

public final class InvoiceGenerator {

    public static String usingString(List<InvoiceLine> items) {

        String result = "";

        for (InvoiceLine item : items) {
            result += item.toString() + "\n";
        }

        return result;
    }

    public static String usingStringBuilder(
            List<InvoiceLine> items) {

        StringBuilder result = new StringBuilder();

        for (InvoiceLine item : items) {
            result.append(item.toString()).append("\n");
        }

        return result.toString();
    }

    public static String usingStringBuffer(
            List<InvoiceLine> items) {

        StringBuffer result = new StringBuffer();

        for (InvoiceLine item : items) {
            result.append(item.toString()).append("\n");
        }

        return result.toString();
    }
}
