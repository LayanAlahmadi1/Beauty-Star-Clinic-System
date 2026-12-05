package com.mycompany.beautystarclinic;

public class MedicalReport {
    private String details;
    private boolean saved = false;

    public MedicalReport(String details) {
        this.details = details;
    }

    public void save() {
        saved = true;
    }

    public boolean isSaved() { return saved; }
    public String getDetails() { return details; }
}
