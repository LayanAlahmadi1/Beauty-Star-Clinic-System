package com.mycompany.beautystarclinic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Session {
    private Patient patient;
    private ClinicService service;
    private Doctor doctor;
    private LocalDate sessionDate;
    private LocalDateTime startTime;
    private String status;          // Scheduled / Completed
    private String doctorNotes;
    private MedicalReport medicalReport;   // has
    private Invoice invoice;               // billed by
    private SMSService smsService = new SMSService();

    public Session(Patient patient, ClinicService service, Doctor doctor, LocalDateTime startTime) {
        this.patient = patient;
        this.service = service;
        this.doctor = doctor;
        this.startTime = startTime;
        this.sessionDate = startTime.toLocalDate();
        this.status = "Scheduled";
    }

    /** True if the doctor has no other session at the same time. */
    public boolean isTimeAvailable() {
        for (LocalDateTime booked : getBookedTimes()) {
            if (booked.equals(startTime)) {
                return false;
            }
        }
        return true;
    }

    /** Times already booked for this session's doctor on this session's date. */
    public LocalDateTime[] getBookedTimes() {
        List<LocalDateTime> booked = new ArrayList<>();
        for (Session s : doctor.getSessions()) {
            if (s != this && s.getSessionDate().equals(sessionDate)) {
                booked.add(s.getStartTime());
            }
        }
        return booked.toArray(new LocalDateTime[0]);
    }

    /** Moves the session to its next status: Scheduled -> Completed. */
    public void updateStatus() {
        if (status.equals("Scheduled")) {
            status = "Completed";
        }
    }

    public void sendBookingConfirmation() {
        smsService.sendSMS(patient.getPhone(), "Booking confirmed: " + service.getName()
                + " with " + doctor.getName() + " on " + sessionDate
                + " at " + startTime.toLocalTime());
    }

    public Patient getPatient() { return patient; }
    public ClinicService getService() { return service; }
    public Doctor getDoctor() { return doctor; }
    public LocalDate getSessionDate() { return sessionDate; }
    public LocalDateTime getStartTime() { return startTime; }
    public String getStatus() { return status; }
    public String getDoctorNotes() { return doctorNotes; }
    public void setDoctorNotes(String doctorNotes) { this.doctorNotes = doctorNotes; }
    public MedicalReport getMedicalReport() { return medicalReport; }
    public void setMedicalReport(MedicalReport medicalReport) { this.medicalReport = medicalReport; }
    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }
    public SMSService getSmsService() { return smsService; }
}
