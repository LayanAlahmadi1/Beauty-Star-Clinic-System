package com.mycompany.beautystarclinic;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class DoctorTest {

    public Doctor doctor;
    public Session session;   // booked, status = Scheduled

    @Before
    public void setUp() {
        Patient patient = new Patient("Sara", "0500000000");
        ClinicService service = new ClinicService("Facial Cleaning", "Deep facial cleaning", 300.0);
        doctor = new Doctor("Dr. Noura", "Dermatology");
        session = patient.bookSession(service, doctor, LocalDateTime.of(2026, 12, 1, 10, 0));
    }

    @Test
    public void testCompleteSession_Valid() {
        System.out.println("completeSession: with medical report and invoice");
        doctor.recordDoctorNotes(session, "Skin is healthy");
        MedicalReport report = doctor.writeMedicalReport(session, "No complications");
        Invoice invoice = doctor.generateInvoice(session);

        doctor.completeSession(report, invoice);

        assertEquals("Completed", session.getStatus());
        assertEquals("Skin is healthy", session.getDoctorNotes());
        assertNotNull(session.getMedicalReport());
        assertNotNull(session.getInvoice());
        assertEquals(300.0, session.getInvoice().getTotalAmount(), 0.001);
        assertEquals("Unpaid", session.getInvoice().getStatus());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCompleteSession_WithoutMedicalReport() {
        System.out.println("completeSession: without medical report");
        MedicalReport noReport = null;
        Invoice invoice = doctor.generateInvoice(session);

        doctor.completeSession(noReport, invoice);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCompleteSession_WithoutInvoice() {
        System.out.println("completeSession: without invoice");
        MedicalReport report = doctor.writeMedicalReport(session, "No complications");
        Invoice noInvoice = null;

        doctor.completeSession(report, noInvoice);
    }

    @Test
    public void testCompleteSession_StatusNotChangedOnFailure() {
        System.out.println("completeSession: status stays Scheduled when it fails");
        Invoice invoice = doctor.generateInvoice(session);

        try {
            doctor.completeSession(null, invoice);
            fail("Expected an IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Scheduled", session.getStatus());
            assertNull(session.getInvoice());
        }
    }

    @Test(expected = IllegalStateException.class)
    public void testCompleteSession_AlreadyCompleted() {
        System.out.println("completeSession: session is already completed");
        MedicalReport report = doctor.writeMedicalReport(session, "No complications");
        Invoice invoice = doctor.generateInvoice(session);
        doctor.completeSession(report, invoice);

        doctor.completeSession(report, invoice);   // second time
    }
}
