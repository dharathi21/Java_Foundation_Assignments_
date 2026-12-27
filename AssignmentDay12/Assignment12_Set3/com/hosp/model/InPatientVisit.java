package com.hosp.model;


public class InPatientVisit extends Visit {

    private int numberOfDays;
    private double perDayCharge;
    private double treatmentCharge;

    public InPatientVisit(int visitId, Patient patient,
                          Doctor doctor, int numberOfDays,
                          double perDayCharge,
                          double treatmentCharge) {

        super(visitId, patient, doctor, VisitType.INPATIENT);

        this.numberOfDays = numberOfDays;
        this.perDayCharge = perDayCharge;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    public double calculateBill() {

        return (numberOfDays * perDayCharge) + treatmentCharge;
    }
}