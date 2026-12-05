package com.mycompany.beautystarclinic;

public class Receptionist {
    private String name;

    public Receptionist(String name) {
        this.name = name;
    }

    /**
     * CORE FUNCTION 2: Register a payment (cash, or card authorized by the bank).
     * The invoice status is updated after the payment is added.
     */
    public Payment registerPayment(Invoice invoice, double amount, String method, String cardNumber) {
        Payment payment = new Payment(invoice, amount, method, cardNumber);
        if (!payment.validatePayment()) {
            throw new IllegalArgumentException("Invalid amount");
        }
        if (method.equals("CARD") && !payment.authorizeCard()) {
            throw new IllegalStateException("Card payment declined by bank");
        }
        invoice.addPayment(payment);
        return payment;
    }

    public void printReceipt(Payment payment) {
        System.out.println("Receipt - Beauty Star Clinic");
        System.out.println("Amount: " + payment.getAmount() + " SAR (" + payment.getMethod() + ")");
        System.out.println("Invoice status: " + payment.getInvoice().getStatus());
    }

    public String getName() { return name; }
}
