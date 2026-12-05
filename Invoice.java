package com.mycompany.beautystarclinic;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private Session session;
    private double totalAmount;
    private String status;   // Unpaid / Partially Paid / Paid
    private List<Payment> payments = new ArrayList<>();   // is paid by

    public Invoice(Session session, double totalAmount) {
        this.session = session;
        this.totalAmount = totalAmount;
        this.status = "Unpaid";
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
        updateStatus();
    }

    public void updateStatus() {
        double paid = getPaidAmount();
        if (paid <= 0) {
            status = "Unpaid";
        } else if (paid < totalAmount) {
            status = "Partially Paid";
        } else {
            status = "Paid";
        }
    }

    public double getPaidAmount() {
        double sum = 0;
        for (Payment p : payments) {
            sum += p.getAmount();
        }
        return sum;
    }

    public double getRemainingAmount() { return totalAmount - getPaidAmount(); }
    public Session getSession() { return session; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public List<Payment> getPayments() { return payments; }
}
