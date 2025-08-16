package com.example.finalp.Arrow.Delivery;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class deliveryData {
    private String batchID;
    private String address;
    private String customerName;
    private String contact;
    private LocalDate deliveryDate;
    private String status;
    private String issue;

    public deliveryData(String batchID, String address, String customerName,
                        String contact, LocalDate deliveryDate, String status) {
        this.batchID = batchID;
        this.address = address;
        this.customerName = customerName;
        this.contact = contact;
        this.deliveryDate = deliveryDate;
        this.status = status;
        this.issue = ""; //
    }

    public String getBatchID() {
        return batchID;
    }

    public String getAddress() {
        return address;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getContact() {
        return contact;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public String getStatus() {
        return status;
    }

    public String getIssue() {
        return issue;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public String getFormattedDate() {
        return deliveryDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
    }

    @Override
    public String toString() {
        return String.format("Batch: %s | Address: %s | Customer: %s | Status: %s | Date: %s",
                batchID, address, customerName, status, getFormattedDate());
    }

    public boolean getDeliveryID() {
        return false;
    }

}