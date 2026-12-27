package com.insurance.model;

public class MotorPolicy extends Policy {

    private double vehicleValue;

    public MotorPolicy(int policyNumber, double vehicleValue) {

        super(policyNumber, PolicyStatus.ACTIVE);

        this.vehicleValue = vehicleValue;
    }

    @Override
    public double calculatePremium() {

        return vehicleValue * 0.05;
    }
}