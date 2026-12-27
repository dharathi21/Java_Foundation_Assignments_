package com.insurance.model;

public class TravelPolicy extends Policy {

    private int travelDays;

    public TravelPolicy(int policyNumber, int travelDays) {

        super(policyNumber, PolicyStatus.ACTIVE);

        this.travelDays = travelDays;
    }

    @Override
    public double calculatePremium() {

        return travelDays * 100;
    }
}