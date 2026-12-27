package com.insurance.app;

public class PremiumCollection {

    public static void main(String[] args) {


        double[][] monthlyCollection = {

                {50000, 60000, 55000},
                {70000, 65000, 75000},
                {40000, 45000, 50000},
                {80000, 85000, 90000}
        };

        String[] regions = {
                "North", "South", "East", "West"
        };

        double grandTotal = 0;

        System.out.println("MONTHLY PREMIUM COLLECTION");
        System.out.println("--------------------------------");

        for (int i = 0; i < monthlyCollection.length; i++) {

            double regionTotal = 0;

            for (int j = 0; j < monthlyCollection[i].length; j++) {

                regionTotal += monthlyCollection[i][j];
            }

            System.out.printf("%-10s Total: Rs. %.2f%n",
                    regions[i], regionTotal);

            grandTotal += regionTotal;
        }

        System.out.println("--------------------------------");

        System.out.printf("Grand Total: Rs. %.2f%n",
                grandTotal);


        // Jagged array: Different branches per region

        double[][] branchCollection = {

                {10000, 12000},

                {15000, 18000, 20000},

                {9000, 11000},

                {25000, 30000, 28000, 32000}
        };

        double overallBranchTotal = 0;

        System.out.println("\nJAGGED ARRAY - BRANCH COLLECTION");
        System.out.println("--------------------------------");

        for (int i = 0; i < branchCollection.length; i++) {

            double branchTotal = 0;

            System.out.println("\n" + regions[i] + " Region");

            for (int j = 0; j < branchCollection[i].length; j++) {

                System.out.printf("Branch %d: Rs. %.2f%n",
                        j + 1, branchCollection[i][j]);

                branchTotal += branchCollection[i][j];
            }

            System.out.printf("Region Total: Rs. %.2f%n",
                    branchTotal);

            overallBranchTotal += branchTotal;
        }

        System.out.println("--------------------------------");

        System.out.printf("Overall Branch Collection: Rs. %.2f%n",
                overallBranchTotal);
    }
}