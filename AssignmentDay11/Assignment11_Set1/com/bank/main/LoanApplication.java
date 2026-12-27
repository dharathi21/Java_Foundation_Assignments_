package com.bank.main;
import com.bank.entity.Applicant;
import com.bank.service.LoanEligibilityService;
public class LoanApplication {
    public static void main(String[] args) {
        var applicant = new Applicant(
                "Dharathi",
                25,
                50000,
                15000,
                750,
                "Salaried",
                1
        );
        var service = new LoanEligibilityService();
        System.out.println("BANK LOAN PRE-SCREENING SYSTEM");
        System.out.println("--------------------------------");
        service.checkEligibility(applicant);
    }
}