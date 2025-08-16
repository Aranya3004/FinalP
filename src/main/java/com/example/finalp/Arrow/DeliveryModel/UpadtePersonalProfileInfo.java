package com.example.finalp.Arrow.DeliveryModel;

public class UpadtePersonalProfileInfo {
    private String staffID;
    private String name;
    private String email;
    private String phone;
    private String address;

    public UpadtePersonalProfileInfo(String staffID, String name, String email, String phone) {
        this.staffID = staffID;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getStaffID() {
        return staffID;
    }

    public void setStaffID(String staffID) {
        this.staffID = staffID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "UpadtePersonalProfileInfo{" +
                "staffID='" + staffID + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
