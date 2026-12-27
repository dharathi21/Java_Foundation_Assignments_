package com.insurance.model;

public abstract class Policy {

    private int policyNumber;
    private PolicyStatus status;

    public Policy(int policyNumber, PolicyStatus status) {

        setPolicyNumber(policyNumber);
        this.status = status;
    }


    public void setPolicyNumber(int policyNumber) {

        if (policyNumber <= 0) {
            throw new IllegalArgumentException(
                    "Policy number must be positive");
        }

        this.policyNumber = policyNumber;
    }

    public int getPolicyNumber() {
        return policyNumber;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyStatus status) {
        this.status = status;
    }


    public abstract double calculatePremium();
}