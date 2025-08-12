package com.example.finalp.Arrow.QCStaffModel;

public class QualityInspectionRes {
    private String result;
    private String batchID;
    private String inspectionNotes;

    public QualityInspectionRes(String result, String batchID, String inspectionNotes) {
        this.result = result;
        this.batchID = batchID;
        this.inspectionNotes = inspectionNotes;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getBatchID() {
        return batchID;
    }

    public void setBatchID(String batchID) {
        this.batchID = batchID;
    }

    public String getInspectionNotes() {
        return inspectionNotes;
    }

    public void setInspectionNotes(String inspectionNotes) {
        this.inspectionNotes = inspectionNotes;
    }

    @Override
    public String toString() {
        return "QualityInspectionRes{" +
                "result='" + result + '\'' +
                ", batchID='" + batchID + '\'' +
                ", inspectionNotes='" + inspectionNotes + '\'' +
                '}';
    }
}
