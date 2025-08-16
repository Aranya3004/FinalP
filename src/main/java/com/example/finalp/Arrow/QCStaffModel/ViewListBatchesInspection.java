package com.example.finalp.Arrow.QCStaffModel;

public class ViewListBatchesInspection {
    private String batchID;
    private String productType;
    private String productionDate;
    private String assignedInspector;
    private String status;

    public ViewListBatchesInspection(String batchID, String productType, String productionDate, String assignedInspector) {
        this.batchID = batchID;
        this.productType = productType;
        this.productionDate = productionDate;
        this.assignedInspector = assignedInspector;
        this.status = "PENDING"; // default
    }

    public String getBatchID() { return batchID; }
    public String getProductType() { return productType; }
    public String getProductionDate() { return productionDate; }
    public String getAssignedInspector() { return assignedInspector; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
