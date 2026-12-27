package com.hosp.model;


public class EmergencyVisit extends Visit {

    private double consultationFee;
    private double treatmentCharge;
    private double surchargePercentage;

    public EmergencyVisit(int visitId, Patient patient,
                          Doctor doctor, double consultationFee,
                          double treatmentCharge,
                          double surchargePercentage) {

        super(visitId, patient, doctor, VisitType.EMERGENCY);

        this.consultationFee = consultationFee;
        this.treatmentCharge = treatmentCharge;
        this.surchargePercentage = surchargePercentage;
    }

    @Override
    public double calculateBill() {

        var subtotal = consultationFee + treatmentCharge;

        return subtotal + (subtotal * surchargePercentage / 100);
    }
}
