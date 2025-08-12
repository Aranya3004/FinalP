package com.example.finalp.Arrow.DeliveryModel;

import java.time.LocalDate;

public class GenDeliverySumReport {
    private String report;
    private LocalDate end;
    private LocalDate start;

    public GenDeliverySumReport(String report, LocalDate end, LocalDate start) {
        this.report = report;
        this.end = end;
        this.start = start;
    }

    public String getReport() {
        return report;
    }

    public void setReport(String report) {
        this.report = report;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    @Override
    public String toString() {
        return "GenDeliverySumReport{" +
                "report='" + report + '\'' +
                ", end=" + end +
                ", start=" + start +
                '}';
    }
}
