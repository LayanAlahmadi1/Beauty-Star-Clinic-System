package com.mycompany.beautystarclinic;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        // sample data
        Patient patient = new Patient("Sara", "0500000000");
        ClinicService service = new ClinicService("Facial Cleaning", "Deep facial cleaning", 300.0);
        Doctor doctor = new Doctor("Dr. Noura", "Dermatology");
        service.addDoctor(doctor);
        Receptionist receptionist = new Receptionist("Reem");
        ClinicManager manager = new ClinicManager("Manager");
        LocalDate date = LocalDate.of(2026, 12, 1);

        List<Session> allSessions = new ArrayList<>();
        List<Payment> allPayments = new ArrayList<>();

        System.out.println("=== 1) Patient books a session ===");
        List<ClinicService> clinicServices = new ArrayList<>();
        clinicServices.add(service);
        System.out.println("Clinic services: " + patient.viewClinicServices(clinicServices).length);
        System.out.println("Available times before: " + patient.viewAvailableTimes(doctor, date).length);
        Session session = patient.bookSession(service, doctor, LocalDateTime.of(2026, 12, 1, 10, 0));
        allSessions.add(session);
        System.out.println("Service : " + session.getService().getName());
        System.out.println("Doctor  : " + session.getDoctor().getName());
        System.out.println("Time    : " + session.getStartTime());
        System.out.println("Status  : " + session.getStatus());
        System.out.println("SMS     : " + session.getSmsService().getLastMessage());
        System.out.println("Available times after : " + patient.viewAvailableTimes(doctor, date).length);

        System.out.println("\n=== 3) Doctor completes the session ===");
        doctor.recordDoctorNotes(session, "Skin is healthy");
        MedicalReport report0 = doctor.writeMedicalReport(session, "Skin cleaned, no complications");
        Invoice invoice = doctor.generateInvoice(session);
        doctor.completeSession(report0, invoice);
        System.out.println("Status  : " + session.getStatus());
        System.out.println("Invoice : " + invoice.getTotalAmount() + " SAR (" + invoice.getStatus() + ")");

        System.out.println("\n=== 2) Receptionist registers payments ===");
        allPayments.add(receptionist.registerPayment(invoice, 100.0, "CASH", null));
        System.out.println("After cash 100 : " + invoice.getStatus());
        Payment card = receptionist.registerPayment(invoice, 200.0, "CARD", "1234567812345678");
        allPayments.add(card);
        System.out.println("After card 200 : " + invoice.getStatus());
        receptionist.printReceipt(card);

        System.out.println("\n=== 4) Clinic manager views the daily report ===");
        DailyReport report = manager.viewDailyReport(date, allSessions, allPayments);
        System.out.println("Date: " + report.getReportDate());
        System.out.println("Total sessions    : " + report.getTotalSessions());
        System.out.println("Completed sessions: " + report.getCompletedSessions());
        System.out.println("Total payments    : " + report.getTotalPayments() + " SAR");
        manager.exportReportAsPDF(report, "output/daily_report.pdf");
        System.out.println("Report exported to output/daily_report.pdf");
    }
}
