
package com.bill.service;

public class Billingservice {

    // Question 1: Calculate electricity bill using four slabs
    public double calculateBill(int units) {

        double bill = 0;

        if (units < 0) {
            return -1;
        }
        else if (units <= 100) {
            bill = units * 1.50;
        }
        else if (units <= 200) {
            bill = (100 * 1.50)
                    + ((units - 100) * 2.50);
        }
        else if (units <= 400) {
            bill = (100 * 1.50)
                    + (100 * 2.50)
                    + ((units - 200) * 4.00);
        }
        else {
            bill = (100 * 1.50)
                    + (100 * 2.50)
                    + (200 * 4.00)
                    + ((units - 400) * 6.00);
        }

        return bill;
    }

    // Question 2: Consumer category using switch expression
    public double calculateFixedCharge(String category) {

        if (category == null) {
            return -1;
        }

        var fixedCharge = switch (category.toLowerCase()) {

            case "domestic" -> 50.0;

            case "commercial" -> 150.0;

            case "industrial" -> 500.0;

            default -> -1.0;
        };

        return fixedCharge;
    }

    // Question 3: Calculate surcharge and rebate
    public double calculateFinalBill(
            double energyCharge,
            double fixedCharge,
            boolean latePayment,
            boolean onlinePayment) {

        var subtotal = energyCharge + fixedCharge;

        var surcharge = 0.0;
        var rebate = 0.0;

        if (latePayment) {
            surcharge = subtotal * 0.05;
        }

        if (onlinePayment) {
            rebate = subtotal * 0.02;
        }

        // Operator precedence:
        // Parentheses are evaluated first.
        // Multiplication is evaluated before addition and subtraction.
        var finalBill = subtotal + surcharge - rebate;

        return finalBill;
    }

    // Display surcharge and rebate separately
    public double calculateSurcharge(double subtotal, boolean latePayment) {

        return latePayment ? subtotal * 0.05 : 0.0;
    }

    public double calculateRebate(double subtotal, boolean onlinePayment) {

        return onlinePayment ? subtotal * 0.02 : 0.0;
    }
}
