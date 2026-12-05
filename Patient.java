package com.mycompany.beautystarclinic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Patient {
    private String name;
    private String phone;

    public Patient(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public ClinicService[] viewClinicServices(List<ClinicService> clinicServices) {
        return clinicServices.toArray(new ClinicService[0]);
    }

    public LocalDateTime[] viewAvailableTimes(Doctor doctor, LocalDate date) {
        return doctor.getAvailableTimes(date);
    }

    /**
     * CORE FUNCTION 1: Book a session with the selected service, doctor and time.
     * Saves the session (status = Scheduled) and sends the booking confirmation by SMS.
     */
    public Session bookSession(ClinicService service, Doctor doctor, LocalDateTime time) {
        if (service == null || doctor == null || time == null) {
            throw new IllegalArgumentException("Service, doctor and time are required");
        }
        Session session = new Session(this, service, doctor, time);
        if (!session.isTimeAvailable()) {
            throw new IllegalStateException("Time not available");
        }
        doctor.addSession(session);
        session.sendBookingConfirmation();
        return session;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
}
