package com.example.finalp.Arrow.QCStaffModel;

public class SubDefectiveBatchReport {
    private String batchID;
    private String defectDescription;

    public SubDefectiveBatchReport(String batchID, String defectDescription) {
        this.batchID = batchID;
        this.defectDescription = defectDescription;
    }

    public String getBatchID() {
        return batchID;
    }

    public void setBatchID(String batchID) {
        this.batchID = batchID;
    }

    public String getDefectDescription() {
        return defectDescription;
    }

    public void setDefectDescription(String defectDescription) {
        this.defectDescription = defectDescription;
    }

    @Override
    public String toString() {
        return "SubDefectiveBatchReport{" +
                "batchID='" + batchID + '\'' +
                ", defectDescription='" + defectDescription + '\'' +
                '}';
    }
}
