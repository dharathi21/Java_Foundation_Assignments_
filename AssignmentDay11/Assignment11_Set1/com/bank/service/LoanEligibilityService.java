package com.bank.service;
import java.lang.Integer;
import com.bank.entity.Applicant;

public class LoanEligibilityService {

    public boolean checkEligibility(Applicant applicant) {


        if (applicant.getAge() >= 21 && applicant.getAge() <= 60) {


            if (applicant.getIncome() > 0 &&
                    (applicant.getEmi() / applicant.getIncome()) * 100 <= 50) {


                if (applicant.getCreditScore() >= 650) {


                    if (applicant.getEmploymentType().equalsIgnoreCase("Salaried")
                            || applicant.getEmploymentType().equalsIgnoreCase("Self-employed")) {


                        if (applicant.getExistingLoans() <= 2) {


                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }

    public void calculateLoanDetails(int creditScore) {

        var result = switch ((Object)creditScore) {

            case Integer score when score >= 750 ->
                    "Premium Loan - Interest Rate: 8.5%";

            case Integer score when score >= 700 ->
                    "Standard Loan - Interest Rate: 9.5%";

            case Integer score when score >= 650 ->
                    "Basic Loan - Interest Rate: 11%";

            default ->
                    "Not Eligible - No Loan Product Available";
        };

        System.out.println("Loan Product: " + result);
    }

    public void printDecisionTable(Applicant[] applicants) {

        System.out.println("\n========== LOAN DECISION TABLE ==========");

        System.out.printf("%-12s %-8s %-12s %-10s %-15s%n",
                "Name", "Age", "Income", "Score", "Decision");

        System.out.println("----------------------------------------------------------");

        for (var applicant : applicants) {

            if (applicant == null) {
                System.out.printf("%-12s %-8s %-12s %-10s %-15s%n",
                        "Unknown", "-", "-", "-", "Invalid Record");
                continue;
            }

            String decision;

            if (applicant.getAge() < 0) {

                decision = "Invalid Age";

            }
            else if (applicant.getIncome() <= 0) {

                decision = "Invalid Income";

            }
            else if (applicant.getCreditScore() < 300 ||
                    applicant.getCreditScore() > 850) {

                decision = "Invalid Score";

            }
            else if (checkEligibility(applicant)) {

                decision = "Approved";

            }
            else {

                decision = "Rejected";
            }

            System.out.printf("%-12s %-8d %-12.2f %-10d %-15s%n",
                    applicant.getName(),
                    applicant.getAge(),
                    applicant.getIncome(),
                    applicant.getCreditScore(),
                    decision);
        }

        System.out.println("==========================================================");
    }
}