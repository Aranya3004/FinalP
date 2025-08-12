package com.example.finalp.Arrow.DeliveryModel;

public class ViewDeliveryPerMetrics {
    private String viewDelivery;

    public ViewDeliveryPerMetrics(String viewDelivery) {
        this.viewDelivery = viewDelivery;
    }

    public String getViewDelivery() {
        return viewDelivery;
    }

    public void setViewDelivery(String viewDelivery) {
        this.viewDelivery = viewDelivery;
    }

    @Override
    public String toString() {
        return "ViewDeliveryPerMetrics{" +
                "viewDelivery='" + viewDelivery + '\'' +
                '}';
    }
}
