package com.example.finalp.Arrow.QCStaffModel;

public class MonitorQualityTrends {
    private String summary;

    public MonitorQualityTrends(String summary) {
        this.summary = summary;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    @Override
    public String toString() {
        return "MonitorQualityTrends{" +
                "summary='" + summary + '\'' +
                '}';
    }
}
