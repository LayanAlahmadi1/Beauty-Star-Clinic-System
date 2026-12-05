package com.mycompany.beautystarclinic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private String name;
    private String specialty;
    private List<Session> sessions = new ArrayList<>();   // conducts

    public Doctor(String name, String specialty) {
        this.name = name;
        this.specialty = specialty;
    }

    public void addSession(Session session) {
        sessions.add(session);
    }

    /** Working hours 09:00 - 16:00 minus the times that are already booked on the date. */
    public LocalDateTime[] getAvailableTimes(LocalDate date) {
        List<LocalDateTime> available = new ArrayList<>();
        for (int hour = 9; hour <= 16; hour++) {
            LocalDateTime time = LocalDateTime.of(date, LocalTime.of(hour, 0));
            boolean booked = false;
            for (Session s : sessions) {
                if (s.getStartTime().equals(time)) {
                    booked = true;
                }
            }
            if (!booked) {
                available.add(time);
            }
        }
        return available.toArray(new LocalDateTime[0]);
    }

    public void recordDoctorNotes(Session session, String notes) {
        session.setDoctorNotes(notes);
    }

    public MedicalReport writeMedicalReport(Session session, String details) {
        MedicalReport report = new MedicalReport(details);
        report.save();
        session.setMedicalReport(report);
        return report;
    }

    public Invoice generateInvoice(Session session) {
        return new Invoice(session, session.getService().getPrice());
    }

    /**
     * CORE FUNCTION 3: Complete a session.
     * A session can be completed only with BOTH a medical report and an invoice.
     */
    public void completeSession(MedicalReport report, Invoice invoice) {
        if (report == null) {
            throw new IllegalArgumentException("Medical report is required");
        }
        if (invoice == null) {
            throw new IllegalArgumentException("Invoice is required");
        }
        Session session = invoice.getSession();
        if (!session.getStatus().equals("Scheduled")) {
            throw new IllegalStateException("Only a scheduled session can be completed");
        }
        session.setMedicalReport(report);
        session.setInvoice(invoice);
        session.updateStatus();      // Scheduled -> Completed
    }

    public List<Session> getSessions() { return sessions; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
}
