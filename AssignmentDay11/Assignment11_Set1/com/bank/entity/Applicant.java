package com.bank.entity;

public class Applicant {

    private String name;
    private int age;
    private double income;
    private double emi;
    private int creditScore;
    private String employmentType;
    private int existingLoans;

    public Applicant(String name, int age, double income, double emi,
                     int creditScore, String employmentType, int existingLoans) {

        this.name = name;
        this.age = age;
        this.income = income;
        this.emi = emi;
        this.creditScore = creditScore;
        this.employmentType = employmentType;
        this.existingLoans = existingLoans;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getIncome() {
        return income;
    }

    public double getEmi() {
        return emi;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public int getExistingLoans() {
        return existingLoans;
    }
}