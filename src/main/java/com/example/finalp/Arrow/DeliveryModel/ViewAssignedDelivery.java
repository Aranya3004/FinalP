package com.example.finalp.Arrow.DeliveryModel;

public class ViewAssignedDelivery {
    private String orderId;
    private String customerName;
    private String address;
    private String contact;
    private String status;

    public ViewAssignedDelivery(final String status) {
        this.status = status;
    }

    public ViewAssignedDelivery(final String orderId, final String customerName, final String address, final String contact, String ready) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.address = address;
        this.contact = contact;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getAddress() {
        return this.address;
    }

    public String getContact() {
        return this.contact;
    }

    public String getStatus() {
        return this.status;
    }
}
