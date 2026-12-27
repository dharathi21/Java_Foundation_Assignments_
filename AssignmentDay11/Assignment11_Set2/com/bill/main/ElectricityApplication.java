
package com.bill.main;

import java.util.Scanner;
import com.bill.service.Billingservice;

public class ElectricityApplication {

    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        var service = new Billingservice();

        System.out.println("================================");
        System.out.println("   ELECTRICITY BILLING SYSTEM");
        System.out.println("================================");

        // Question 2: Consumer category
        System.out.println("\nSelect Consumer Category:");
        System.out.println("1. Domestic");
        System.out.println("2. Commercial");
        System.out.println("3. Industrial");

        System.out.print("Enter category: ");
        var categoryChoice = scanner.nextInt();

        var category = switch (categoryChoice) {
            case 1 -> "Domestic";
            case 2 -> "Commercial";
            case 3 -> "Industrial";
            default -> "Invalid";
        };

        var fixedCharge = service.calculateFixedCharge(category);

        if (fixedCharge < 0) {
            System.out.println("Invalid consumer category!");
            scanner.close();
            return;
        }

        // Question 3: Payment details
        System.out.print("Is payment late? (true/false): ");
        var latePayment = scanner.nextBoolean();

        System.out.print("Is payment online? (true/false): ");
        var onlinePayment = scanner.nextBoolean();

        // Question 4: Read meter readings using do-while
        var monthlyUnits = new int[12];

        var month = 0;
        var units = -1;

        System.out.println("\nEnter monthly meter readings.");
        System.out.println("Enter 0 to stop entering readings.");

        do {

            System.out.print("Enter units for month "
                    + (month + 1) + ": ");

            units = scanner.nextInt();

            // Skip invalid negative readings
            if (units < 0) {
                System.out.println("Invalid reading! Try again.");
                continue;
            }

            if (units != 0) {
                monthlyUnits[month] = units;
                month++;
            }

        } while (units != 0 && month < 12);

        // Question 4: Generate 12-month statement using for loop
        System.out.println("\n==============================================");
        System.out.println("       12-MONTH ELECTRICITY STATEMENT");
        System.out.println("==============================================");

        System.out.println("Consumer Category: " + category);

        System.out.printf("%-12s %-8s %-12s %-12s %-12s %-12s%n",
                "Month", "Units", "Energy", "Fixed",
                "Surcharge", "Rebate");

        System.out.println("--------------------------------------------------------------------------");

        String[] months = {
                "January", "February", "March",
                "April", "May", "June",
                "July", "August", "September",
                "October", "November", "December"
        };

        var totalUnits = 0;
        var totalEnergy = 0.0;
        var totalFixed = 0.0;
        var totalSurcharge = 0.0;
        var totalRebate = 0.0;
        var totalBill = 0.0;

        for (int i = 0; i < 12; i++) {

            var energyCharge = service.calculateBill(monthlyUnits[i]);

            var subtotal = energyCharge + fixedCharge;

            var surcharge = service.calculateSurcharge(
                    subtotal, latePayment);

            var rebate = service.calculateRebate(
                    subtotal, onlinePayment);

            var finalBill = service.calculateFinalBill(
                    energyCharge,
                    fixedCharge,
                    latePayment,
                    onlinePayment);

            System.out.printf(
                    "%-12s %-8d %-12.2f %-12.2f %-12.2f %-12.2f%n",
                    months[i],
                    monthlyUnits[i],
                    energyCharge,
                    fixedCharge,
                    surcharge,
                    rebate
            );

            totalUnits += monthlyUnits[i];
            totalEnergy += energyCharge;
            totalFixed += fixedCharge;
            totalSurcharge += surcharge;
            totalRebate += rebate;
            totalBill += finalBill;
        }

        System.out.println("--------------------------------------------------------------------------");

        System.out.println("\nANNUAL SUMMARY");

        System.out.println("Total Units: " + totalUnits);

        System.out.printf("Total Energy Charge: Rs. %.2f%n",
                totalEnergy);

        System.out.printf("Total Fixed Charge: Rs. %.2f%n",
                totalFixed);

        System.out.printf("Total Surcharge: Rs. %.2f%n",
                totalSurcharge);

        System.out.printf("Total Rebate: Rs. %.2f%n",
                totalRebate);

        System.out.println("--------------------------------");

        System.out.printf("TOTAL ANNUAL BILL: Rs. %.2f%n",
                totalBill);

        System.out.println("================================");

        scanner.close();
    }
}
