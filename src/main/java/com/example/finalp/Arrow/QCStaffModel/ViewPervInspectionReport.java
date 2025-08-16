package com.example.finalp.Arrow.QCStaffModel;

public class ViewPervInspectionReport {
    private String batchID;
    private String result;
    private String notes;

    public ViewPervInspectionReport(final String batchID, final String result, final String notes) {
        this.batchID = batchID;
        this.result = result;
        this.notes = notes;
    }

    public String getBatchID() {
        return this.batchID;
    }

    public void setBatchID(final String batchID) {
        this.batchID = batchID;
    }

    public String getResult() {
        return this.result;
    }

    public void setResult(final String result) {
        this.result = result;
    }

    public String getNotes() {
        return this.notes;
    }

    public void setNotes(final String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "ViewPervInspectionReport{" +
                "batchID='" + batchID + '\'' +
                ", result='" + result + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
