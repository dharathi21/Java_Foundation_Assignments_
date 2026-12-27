
package com.bill.main;

public class PrimitiveCastingDemo {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   PRIMITIVE CASTING DEMO");
        System.out.println("================================");

        // 1. Integer division issue
        int units = 250;
        int days = 30;

        double wrongAverage = units / days;

        double correctAverage = (double) units / days;

        System.out.println("\n1. INTEGER DIVISION");

        System.out.println("Wrong Average: " + wrongAverage);

        System.out.println("Correct Average: " + correctAverage);


        // 2. Integer overflow issue
        int consumption = 50000;
        int rate = 50000;

        int wrongBill = consumption * rate;

        long correctBill = (long) consumption * rate;

        System.out.println("\n2. INTEGER OVERFLOW");

        System.out.println("Wrong Bill: " + wrongBill);

        System.out.println("Correct Bill: " + correctBill);


        // 3. Double to int casting issue
        double electricityBill = 1250.75;

        int wrongAmount = (int) electricityBill;

        int correctAmount = (int) Math.round(electricityBill);

        System.out.println("\n3. DOUBLE TO INT CASTING");

        System.out.println("Wrong Amount: " + wrongAmount);

        System.out.println("Correct Amount: " + correctAmount);

        System.out.println("\n================================");
    }
}
