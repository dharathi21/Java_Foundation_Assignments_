package com.insurance.model;

public class HealthPolicy extends Policy {

    private int age;
    private double coverageAmount;

    public HealthPolicy(int policyNumber, int age,
                        double coverageAmount) {

        super(policyNumber, PolicyStatus.ACTIVE);

        this.age = age;
        this.coverageAmount = coverageAmount;
    }

    @Override
    public double calculatePremium() {

        if (age <= 40) {
            return coverageAmount * 0.03;
        }
        else {
            return coverageAmount * 0.05;
        }
    }
}