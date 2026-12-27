package com.insurance.app;

import com.insurance.model.*;

public class InsuranceApplication {

    public static void main(String[] args) {


        Policy[] policies = {

                new MotorPolicy(101, 500000),
                new HealthPolicy(102, 35, 300000),
                new TravelPolicy(103, 10),

                new MotorPolicy(104, 800000),
                new HealthPolicy(105, 45, 500000),
                new TravelPolicy(106, 15),

                new MotorPolicy(107, 600000),
                new HealthPolicy(108, 30, 400000),

                // Question 5: New Home Policy
                new HomePolicy(109, 1000000)
        };

        System.out.println("==================================");
        System.out.println("    INSURANCE PREMIUM REPORT");
        System.out.println("==================================");


        for (Policy policy : policies) {

            System.out.println("Policy Number: "
                    + policy.getPolicyNumber());

            System.out.println("Policy Status: "
                    + policy.getStatus());

            System.out.printf("Premium: Rs. %.2f%n",
                    policy.calculatePremium());

            System.out.println("----------------------------------");
        }

        System.out.println("Total Policies: " + policies.length);
    }
}