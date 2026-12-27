package com.hosp.app;



import com.hosp.model.*;

public class HospitalApplication {

    public static void main(String[] args) {

        var patient1 = new Patient(101, "Arun", 25);
        var patient2 = new Patient(102, "Priya", 35);
        var patient3 = new Patient(103, "Kumar", 45);

        var patient4 = new Patient(104, "Divya", 28);
        var patient5 = new Patient(105, "Ravi", 50);


        var doctor1 = new Doctor(201, "Dr. Raj", "Cardiology");
        var doctor2 = new Doctor(202, "Dr. Meena", "Neurology");
        var doctor3 = new Doctor(203, "Dr. Kumar", "Emergency");


        Visit[] visits = {

                new OutPatientVisit(
                        1001, patient1, doctor1, 500, 1000),

                new InPatientVisit(
                        1002, patient2, doctor2, 3, 2000, 5000),

                new EmergencyVisit(
                        1003, patient3, doctor3, 1000, 4000, 20),

                new OutPatientVisit(
                        1004, patient4, doctor1, 600, 1500),

                new InPatientVisit(
                        1005, patient5, doctor2, 5, 2500, 7000)
        };

        System.out.println("========================================");
        System.out.println("       HOSPITAL BILLING SYSTEM");
        System.out.println("========================================");


        for (Visit visit : visits) {

            System.out.println("\n--------------- INVOICE ---------------");

            System.out.println("Visit ID: "
                    + visit.getVisitId());

            System.out.println("Patient ID: "
                    + visit.getPatient().getPatientId());

            System.out.println("Patient Name: "
                    + visit.getPatient().getPatientName());

            System.out.println("Doctor Name: "
                    + visit.getDoctor().getDoctorName());

            System.out.println("Department: "
                    + visit.getDoctor().getDepartment());

            System.out.println("Visit Type: "
                    + visit.getVisitType());

            System.out.printf("Total Bill: Rs. %.2f%n",
                    visit.calculateBill());

            // Demonstrate overloaded method with 10% discount
            System.out.printf("Bill after 10%% discount: Rs. %.2f%n",
                    visit.calculateBill(10));

            System.out.println("---------------------------------------");
        }

        System.out.println("\nTotal Visits: " + visits.length);
    }
}