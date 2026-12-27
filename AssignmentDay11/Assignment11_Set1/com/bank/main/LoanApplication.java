package com.bank.main;

import com.bank.entity.Applicant;
import com.bank.service.LoanEligibilityService;

public class LoanApplication {

    public static void main(String[] args) {

        var applicants = new Applicant[] {

                new Applicant("Arun", 25, 50000, 15000, 750, "Salaried", 1),
                new Applicant("Priya", 30, 60000, 20000, 720, "Salaried", 1),
                new Applicant("Kumar", 45, 70000, 25000, 680, "Self-employed", 2),
                new Applicant("Ravi", 18, 40000, 10000, 760, "Salaried", 0),
                new Applicant("Divya", 28, 45000, 30000, 700, "Salaried", 1),
                new Applicant("Manoj", 35, 80000, 20000, 780, "Salaried", 1),
                new Applicant("Anu", 40, 55000, 15000, 730, "Self-employed", 1),
                null,
                new Applicant("Vijay", 50, 90000, 25000, 800, "Salaried", 3),
                new Applicant("Meena", 32, 65000, 18000, 760, "Salaried", 1)
        };

        var service = new LoanEligibilityService();
        var approvalCount = 0;
        var dailyLimit = 3;
        for (int i = 0; i < applicants.length; i++) {
            var applicant = applicants[i];
            if (applicant == null || applicant.getIncome() <= 0
                    || applicant.getEmi() < 0) {
                System.out.println("Applicant " + (i + 1) + ": Invalid record skipped");
                continue;
            }
            if (service.checkEligibility(applicant)) {
                approvalCount++;
                System.out.println(applicant.getName() + ": Loan Approved");

            } else {
                System.out.println(applicant.getName() + ": Loan Rejected");
            }

            if (approvalCount == dailyLimit) {

                System.out.println("Daily approval limit reached!");
                break;
            }
        }

        System.out.println("Total Approvals: " + approvalCount);
        service.printDecisionTable(applicants);

    }
}