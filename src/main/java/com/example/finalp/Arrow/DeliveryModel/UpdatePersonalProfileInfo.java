package com.example.finalp.Arrow.DeliveryModel;

public class UpdatePersonalProfileInfo {
    private String phone;
    private String name;
    private String address;

    public UpdatePersonalProfileInfo(String phone, String name, String address) {
        this.phone = phone;
        this.name = name;
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "UpdatePersonalProfileInfo{" +
                "phone='" + phone + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
