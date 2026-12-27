package com.hosp.model;



public abstract class Visit {

    private final int visitId;

    private Patient patient;
    private Doctor doctor;

    private VisitType visitType;

    public Visit(int visitId, Patient patient,
                 Doctor doctor, VisitType visitType) {

        if (visitId <= 0) {
            throw new IllegalArgumentException(
                    "Visit ID must be positive");
        }

        this.visitId = visitId;
        this.patient = patient;
        this.doctor = doctor;
        this.visitType = visitType;
    }

    public int getVisitId() {
        return visitId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public VisitType getVisitType() {
        return visitType;
    }


    public abstract double calculateBill();


    public double calculateBill(double discountPercentage) {

        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException(
                    "Invalid discount percentage");
        }

        return calculateBill()
                - (calculateBill() * discountPercentage / 100);
    }
}
