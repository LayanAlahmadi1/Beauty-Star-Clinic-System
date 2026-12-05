package com.mycompany.beautystarclinic;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ReceptionistTest {

    public Receptionist receptionist;
    public Invoice invoice;   // 300 SAR, unpaid

    @Before
    public void setUp() {
        receptionist = new Receptionist("Reem");
        Patient patient = new Patient("Sara", "0500000000");
        ClinicService service = new ClinicService("Facial Cleaning", "Deep facial cleaning", 300.0);
        Doctor doctor = new Doctor("Dr. Noura", "Dermatology");
        Session session = patient.bookSession(service, doctor, LocalDateTime.of(2026, 12, 1, 10, 0));
        MedicalReport report = doctor.writeMedicalReport(session, "No complications");
        invoice = doctor.generateInvoice(session);
        doctor.completeSession(report, invoice);
    }

    @Test
    public void testRegisterPayment_CashPartial() {
        System.out.println("registerPayment: cash partial payment");
        double amount = 100.0;
        double expRemaining = 200.0;

        Payment result = receptionist.registerPayment(invoice, amount, "CASH", null);

        assertNotNull(result);
        assertEquals(amount, result.getAmount(), 0.001);
        assertEquals("Partially Paid", invoice.getStatus());
        assertEquals(expRemaining, invoice.getRemainingAmount(), 0.001);
    }

    @Test
    public void testRegisterPayment_CardFullyPaid() {
        System.out.println("registerPayment: card full payment");
        String cardNumber = "1234567812345678";

        Payment result = receptionist.registerPayment(invoice, 300.0, "CARD", cardNumber);

        assertNotNull(result);
        assertTrue(result.authorizeCard());
        assertEquals("Paid", invoice.getStatus());
        assertTrue(invoice.getRemainingAmount() == 0);
    }

    @Test(expected = IllegalStateException.class)
    public void testRegisterPayment_CardDeclined() {
        System.out.println("registerPayment: card declined by bank");
        String cardNumber = "1234";   // invalid card number

        Payment result = receptionist.registerPayment(invoice, 300.0, "CARD", cardNumber);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRegisterPayment_InvalidAmount() {
        System.out.println("registerPayment: amount bigger than the invoice");
        double amount = 500.0;

        Payment result = receptionist.registerPayment(invoice, amount, "CASH", null);
    }

    @Test
    public void testValidatePayment_ValidAndInvalid() {
        System.out.println("validatePayment: valid and invalid amounts");

        Payment valid = new Payment(invoice, 300.0, "CASH", null);
        Payment negative = new Payment(invoice, -5.0, "CASH", null);

        assertTrue(valid.validatePayment());
        assertFalse(negative.validatePayment());
    }
}
