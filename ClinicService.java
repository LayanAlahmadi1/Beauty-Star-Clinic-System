package com.mycompany.beautystarclinic;

import java.util.ArrayList;
import java.util.List;

public class ClinicService {
    private String name;
    private String description;
    private double price;
    private List<Doctor> doctors = new ArrayList<>();   // provides (1..*)

    public ClinicService(String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public Doctor[] getDoctors() {
        return doctors.toArray(new Doctor[0]);
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
}
