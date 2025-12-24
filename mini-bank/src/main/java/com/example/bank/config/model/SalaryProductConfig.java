package com.example.bank.config.model;

public class SalaryProductConfig {

    private String code;
    private int minAge;
    private double minTransactionAmount;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public double getminTransactionAmount() {
        return minTransactionAmount;
    }

    public void setMinTransactionAmount(double minTransactionAmount) {
        this.minTransactionAmount = minTransactionAmount;
    }
}
