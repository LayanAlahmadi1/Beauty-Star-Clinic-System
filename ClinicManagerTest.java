package com.mycompany.beautystarclinic;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ClinicManagerTest {

    public ClinicManager manager;
    public List<Session> sessions;
    public List<Payment> payments;
    public LocalDate date = LocalDate.of(2026, 12, 1);

    @Before
    public void setUp() {
        manager = new ClinicManager("Manager");
        sessions = new ArrayList<>();
        payments = new ArrayList<>();

        Patient patient = new Patient("Sara", "0500000000");
        ClinicService service = new ClinicService("Facial Cleaning", "Deep facial cleaning", 300.0);
        Doctor doctor = new Doctor("Dr. Noura", "Dermatology");
        Receptionist receptionist = new Receptionist("Reem");

        // session 1: completed, 200 SAR paid
        Session s1 = patient.bookSession(service, doctor, LocalDateTime.of(2026, 12, 1, 10, 0));
        MedicalReport report = doctor.writeMedicalReport(s1, "No complications");
        Invoice invoice = doctor.generateInvoice(s1);
        doctor.completeSession(report, invoice);
        payments.add(receptionist.registerPayment(invoice, 200.0, "CASH", null));
        sessions.add(s1);

        // session 2: still scheduled
        sessions.add(patient.bookSession(service, doctor, LocalDateTime.of(2026, 12, 1, 11, 0)));
    }

    @Test
    public void testViewDailyReport_Valid() {
        System.out.println("viewDailyReport: sessions and payments of the day");

        DailyReport result = manager.viewDailyReport(date, sessions, payments);

        assertNotNull(result);
        assertEquals(2, result.getTotalSessions());
        assertEquals(1, result.getCompletedSessions());
        assertEquals(200.0, result.getTotalPayments(), 0.001);
    }

    @Test
    public void testViewDailyReport_EmptyDay() {
        System.out.println("viewDailyReport: day without sessions");
        LocalDate emptyDay = LocalDate.of(2030, 1, 1);

        DailyReport result = manager.viewDailyReport(emptyDay, sessions, payments);

        assertEquals(0, result.getTotalSessions());
        assertEquals(0.0, result.getTotalPayments(), 0.001);
    }

    @Test
    public void testExportReportAsPDF_CreatesFile() throws IOException {
        System.out.println("exportReportAsPDF: PDF file is created");
        DailyReport report = manager.viewDailyReport(date, sessions, payments);
        String path = "output/test_daily_report.pdf";

        manager.exportReportAsPDF(report, path);

        File file = new File(path);
        assertTrue(file.exists());
        assertFalse(file.length() == 0);
        byte[] header = new byte[4];
        try (FileInputStream in = new FileInputStream(file)) {
            in.read(header);
        }
        assertEquals("%PDF", new String(header));
    }
}
