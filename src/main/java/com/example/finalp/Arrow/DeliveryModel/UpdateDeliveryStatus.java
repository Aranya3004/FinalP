package com.example.finalp.Arrow.DeliveryModel;

import java.time.LocalDate;

public class UpdateDeliveryStatus {
    private String deliveryID;
    private String statusID;
    private LocalDate delivery;

    public UpdateDeliveryStatus(String deliveryID, String statusID, LocalDate delivery) {
        this.deliveryID = deliveryID;
        this.statusID = statusID;
        this.delivery = delivery;
    }

    public String getDeliveryID() {
        return deliveryID;
    }

    public void setDeliveryID(String deliveryID) {
        this.deliveryID = deliveryID;
    }

    public String getStatusID() {
        return statusID;
    }

    public void setStatusID(String statusID) {
        this.statusID = statusID;
    }

    public LocalDate getDelivery() {
        return delivery;
    }

    public void setDelivery(LocalDate delivery) {
        this.delivery = delivery;
    }

    @Override
    public String toString() {
        return "UpdateDeliveryStatus{" +
                "deliveryID='" + deliveryID + '\'' +
                ", statusID='" + statusID + '\'' +
                ", delivery=" + delivery +
                '}';
    }
}
