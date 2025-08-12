package com.example.finalp.Arrow.QCStaffModel;

import java.time.LocalDate;

public class GenInspectionReport {
    private String report;
    private LocalDate start;
    private LocalDate end;

    public GenInspectionReport(String report, LocalDate start, LocalDate end) {
        this.report = report;
        this.start = start;
        this.end = end;
    }

    public String getReport() {
        return report;
    }

    public void setReport(String report) {
        this.report = report;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    @Override
    public String toString() {
        return "GenInspectionReport{" +
                "report='" + report + '\'' +
                ", start=" + start +
                ", end=" + end +
                '}';
    }
}

