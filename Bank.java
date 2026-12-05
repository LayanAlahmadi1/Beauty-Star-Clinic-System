package com.mycompany.beautystarclinic;

/** Simulated external bank used to authorize card payments. */
public class Bank {
    private String bankName = "Clinic Bank";

    public boolean authorizeCard(String cardNumber, double amount) {
        return cardNumber != null
                && cardNumber.matches("\\d{16}")
                && amount > 0;
    }

    public String getBankName() { return bankName; }
}
