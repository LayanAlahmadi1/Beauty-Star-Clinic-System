package com.mycompany.beautystarclinic;

public class Payment {
    private Invoice invoice;
    private double amount;
    private String method;       // CASH / CARD
    private String cardNumber;   // only for CARD
    private Bank bank = new Bank();

    public Payment(Invoice invoice, double amount, String method, String cardNumber) {
        this.invoice = invoice;
        this.amount = amount;
        this.method = method;
        this.cardNumber = cardNumber;
    }

    /** Payment amount must be positive and not more than the remaining amount of the invoice. */
    public boolean validatePayment() {
        return invoice != null && method != null
                && amount > 0 && amount <= invoice.getRemainingAmount();
    }

    /** Asks the bank to authorize the card payment. */
    public boolean authorizeCard() {
        return bank.authorizeCard(cardNumber, amount);
    }

    public Invoice getInvoice() { return invoice; }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }
}
