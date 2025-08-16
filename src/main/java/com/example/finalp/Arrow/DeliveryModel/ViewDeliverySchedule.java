package com.example.finalp.Arrow.DeliveryModel;

import javafx.collections.ObservableArray;

import java.time.LocalDate;

public class ViewDeliverySchedule  {
    private String deliveryId;
    private String address;
    private String time;
    private LocalDate date;

    public ViewDeliverySchedule(final String deliveryId, final String address, final String time, final LocalDate date) {
        this.deliveryId = deliveryId;
        this.address = address;
        this.time = time;
        this.date = date;
    }

    public String getDeliveryId() {
        return this.deliveryId;
    }

    public String getAddress() {
        return this.address;
    }

    public String getTime() {
        return this.time;
    }

    public LocalDate getDate() {
        return this.date;
    }
}
