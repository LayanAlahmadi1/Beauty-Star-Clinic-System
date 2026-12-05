package com.mycompany.beautystarclinic;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailyReport {
    private LocalDate reportDate;
    private List<Session> sessions = new ArrayList<>();   // summarizes
    private List<Payment> payments = new ArrayList<>();   // covers

    public DailyReport(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    /** Collects the sessions of the report date and the payments that cover them. */
    public void getSessionsAndPayments(List<Session> allSessions, List<Payment> allPayments) {
        sessions.clear();
        payments.clear();
        for (Session s : allSessions) {
            if (s.getSessionDate().equals(reportDate)) {
                sessions.add(s);
            }
        }
        for (Payment p : allPayments) {
            if (p.getInvoice().getSession().getSessionDate().equals(reportDate)) {
                payments.add(p);
            }
        }
    }

    public int getTotalSessions() { return sessions.size(); }

    public int getCompletedSessions() {
        int count = 0;
        for (Session s : sessions) {
            if (s.getStatus().equals("Completed")) {
                count++;
            }
        }
        return count;
    }

    public double getTotalPayments() {
        double sum = 0;
        for (Payment p : payments) {
            sum += p.getAmount();
        }
        return sum;
    }

    public LocalDate getReportDate() { return reportDate; }

    /** Creates a simple one-page PDF file that contains the daily report. */
    public void exportAsPDF(String filePath) throws IOException {
        String[] lines = {
            "Beauty Star Clinic - Daily Report",
            "Date: " + reportDate,
            "Total sessions: " + getTotalSessions(),
            "Completed sessions: " + getCompletedSessions(),
            "Total payments: " + getTotalPayments() + " SAR"
        };
        StringBuilder content = new StringBuilder("BT /F1 16 Tf 60 760 Td 26 TL\n");
        for (String line : lines) {
            content.append("(").append(line.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)"))
                   .append(") Tj T*\n");
        }
        content.append("ET");
        byte[] stream = content.toString().getBytes(StandardCharsets.ISO_8859_1);

        String[] objects = {
            "<< /Type /Catalog /Pages 2 0 R >>",
            "<< /Type /Pages /Kids [3 0 R] /Count 1 >>",
            "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] /Contents 4 0 R "
                + "/Resources << /Font << /F1 5 0 R >> >> >>",
            "<< /Length " + stream.length + " >>\nstream\n" + content + "\nendstream",
            "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>"
        };

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int[] offsets = new int[objects.length];
        out.write("%PDF-1.4\n".getBytes(StandardCharsets.ISO_8859_1));
        for (int i = 0; i < objects.length; i++) {
            offsets[i] = out.size();
            out.write(((i + 1) + " 0 obj\n" + objects[i] + "\nendobj\n").getBytes(StandardCharsets.ISO_8859_1));
        }
        int xref = out.size();
        StringBuilder trailer = new StringBuilder("xref\n0 " + (objects.length + 1) + "\n0000000000 65535 f \n");
        for (int offset : offsets) {
            trailer.append(String.format("%010d 00000 n \n", offset));
        }
        trailer.append("trailer\n<< /Size ").append(objects.length + 1).append(" /Root 1 0 R >>\n")
               .append("startxref\n").append(xref).append("\n%%EOF\n");
        out.write(trailer.toString().getBytes(StandardCharsets.ISO_8859_1));

        File file = new File(filePath);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();   // create the output folder if it does not exist
        }
        try (FileOutputStream fos = new FileOutputStream(file)) {
            out.writeTo(fos);
        }
    }
}
