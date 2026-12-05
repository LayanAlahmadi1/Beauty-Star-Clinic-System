package com.mycompany.beautystarclinic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PatientTest {

    public Patient patient;
    public ClinicService service;
    public Doctor doctor;
    public LocalDate date = LocalDate.of(2026, 12, 1);
    public LocalDateTime time = LocalDateTime.of(2026, 12, 1, 10, 0);

    @Before
    public void setUp() {
        patient = new Patient("Sara", "0500000000");
        service = new ClinicService("Facial Cleaning", "Deep facial cleaning", 300.0);
        doctor = new Doctor("Dr. Noura", "Dermatology");
        service.addDoctor(doctor);
    }

    @Test
    public void testViewClinicServices_Valid() {
        System.out.println("viewClinicServices: returns the clinic services");
        List<ClinicService> clinicServices = new ArrayList<>();
        clinicServices.add(service);

        ClinicService[] result = patient.viewClinicServices(clinicServices);

        assertEquals(1, result.length);
        assertEquals("Facial Cleaning", result[0].getName());
        assertEquals(1, result[0].getDoctors().length);
    }

    @Test
    public void testViewAvailableTimes_AllTimes() {
        System.out.println("viewAvailableTimes: doctor without bookings");
        LocalDateTime[] expTimes = new LocalDateTime[8];
        for (int i = 0; i < 8; i++) {
            expTimes[i] = LocalDateTime.of(2026, 12, 1, 9 + i, 0);   // 09:00 ... 16:00
        }

        LocalDateTime[] result = patient.viewAvailableTimes(doctor, date);

        assertArrayEquals(expTimes, result);
    }

    @Test
    public void testBookSession_Valid() {
        System.out.println("bookSession: valid booking");
        String expStatus = "Scheduled";

        Session result = patient.bookSession(service, doctor, time);

        assertNotNull(result);
        assertEquals(expStatus, result.getStatus());
        assertEquals("Facial Cleaning", result.getService().getName());
        assertEquals("Dr. Noura", result.getDoctor().getName());
        assertEquals(time, result.getStartTime());
        assertEquals(date, result.getSessionDate());
    }

    @Test
    public void testBookSession_SmsConfirmation() {
        System.out.println("bookSession: SMS confirmation is sent");
        String expMessage = "Booking confirmed: Facial Cleaning with Dr. Noura on 2026-12-01 at 10:00";

        Session result = patient.bookSession(service, doctor, time);

        assertEquals("0500000000", result.getSmsService().getLastPhone());
        assertEquals(expMessage, result.getSmsService().getLastMessage());
    }

    @Test
    public void testBookSession_BookedTimeIsRemoved() {
        System.out.println("bookSession: booked time is no longer available");

        patient.bookSession(service, doctor, time);
        LocalDateTime[] result = patient.viewAvailableTimes(doctor, date);

        assertEquals(7, result.length);
        for (LocalDateTime t : result) {
            assertFalse(t.equals(time));
        }
    }

    @Test(expected = IllegalStateException.class)
    public void testBookSession_TimeNotAvailable() {
        System.out.println("bookSession: time not available");
        patient.bookSession(service, doctor, time);

        Session result = patient.bookSession(service, doctor, time);   // same time again
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBookSession_MissingDoctor() {
        System.out.println("bookSession: doctor is null");
        Doctor noDoctor = null;

        Session result = patient.bookSession(service, noDoctor, time);
    }
}
