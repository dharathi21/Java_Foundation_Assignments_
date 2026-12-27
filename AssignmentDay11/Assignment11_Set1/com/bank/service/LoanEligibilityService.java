package com.bank.service;

import com.bank.entity.Applicant;

public class LoanEligibilityService {

    public void checkEligibility(Applicant applicant) {
        if (applicant.getAge() >= 21 && applicant.getAge() <= 60) {

            System.out.println("Age: Eligible");

            double ratio = (applicant.getEmi() / applicant.getIncome()) * 100;

            if (ratio <= 50) {

                System.out.println("Income-to-EMI Ratio: Eligible");
                if (applicant.getCreditScore() >= 750) {
                    System.out.println("Credit Score: Excellent");

                } else if (applicant.getCreditScore() >= 650) {
                    System.out.println("Credit Score: Good");

                } else {
                    System.out.println("Credit Score: Rejected");
                    System.out.println("Final Decision: Loan Rejected");
                    return;
                }
                if (applicant.getEmploymentType().equalsIgnoreCase("Salaried")
                        || applicant.getEmploymentType().equalsIgnoreCase("Self-employed")) {

                    System.out.println("Employment Type: Eligible");

                    if (applicant.getExistingLoans() <= 2) {

                        System.out.println("Existing Loans: Eligible");

                        System.out.println("Final Decision: Loan Approved");

                    } else {
                        System.out.println("Existing Loans: Exceeds Limit");
                        System.out.println("Final Decision: Loan Rejected");
                    }

                } else {
                    System.out.println("Employment Type: Not Eligible");
                    System.out.println("Final Decision: Loan Rejected");
                }

            } else {
                System.out.println("Income-to-EMI Ratio: Too High");
                System.out.println("Final Decision: Loan Rejected");
            }

        } else {
            System.out.println("Age: Not Eligible");
            System.out.println("Final Decision: Loan Rejected");
        }
    }
}