package com.mycompany.beautystarclinic;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class ClinicManager {
    private String name;

    public ClinicManager(String name) {
        this.name = name;
    }

    /**
     * CORE FUNCTION 4: View the daily report (sessions and payments of the date).
     * The lists represent the data read from the database.
     */
    public DailyReport viewDailyReport(LocalDate date, List<Session> allSessions, List<Payment> allPayments) {
        if (date == null) {
            throw new IllegalArgumentException("Date is required");
        }
        DailyReport report = new DailyReport(date);
        report.getSessionsAndPayments(allSessions, allPayments);
        return report;
    }

    public void exportReportAsPDF(DailyReport report, String filePath) throws IOException {
        report.exportAsPDF(filePath);
    }

    public String getName() { return name; }
}
