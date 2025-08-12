package com.example.finalp.Arrow.DeliveryModel;

public class ReportDeliveryIssues {
    private String deliveryID;
    private String issuesDescription;

    public ReportDeliveryIssues(String deliveryID, String issuesDescription) {
        this.deliveryID = deliveryID;
        this.issuesDescription = issuesDescription;
    }

    public String getDeliveryID() {
        return deliveryID;
    }

    public void setDeliveryID(String deliveryID) {
        this.deliveryID = deliveryID;
    }

    public String getIssuesDescription() {
        return issuesDescription;
    }

    public void setIssuesDescription(String issuesDescription) {
        this.issuesDescription = issuesDescription;
    }

    @Override
    public String toString() {
        return "ReportDeliveryIssues{" +
                "deliveryID='" + deliveryID + '\'' +
                ", issuesDescription='" + issuesDescription + '\'' +
                '}';
    }
}
