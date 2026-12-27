package com.insurance.model;

public class HomePolicy extends Policy {

    private double propertyValue;

    public HomePolicy(int policyNumber, double propertyValue) {

        super(policyNumber, PolicyStatus.ACTIVE);

        if (propertyValue <= 0) {
            throw new IllegalArgumentException(
                    "Property value must be positive");
        }

        this.propertyValue = propertyValue;
    }

    @Override
    public double calculatePremium() {

        return propertyValue * 0.02;
    }
}