package com.hosp.model;



public class OutPatientVisit extends Visit {

    private double consultationFee;
    private double treatmentCharge;

    public OutPatientVisit(int visitId, Patient patient,
                           Doctor doctor, double consultationFee,
                           double treatmentCharge) {

        super(visitId, patient, doctor, VisitType.OUTPATIENT);

        this.consultationFee = consultationFee;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    public double calculateBill() {

        return consultationFee + treatmentCharge;
    }
}