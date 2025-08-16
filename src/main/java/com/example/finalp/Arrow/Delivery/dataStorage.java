package com.example.finalp.Arrow.Delivery;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import java.util.ArrayList;

public class dataStorage {
    static ArrayList<deliveryData> deliveryDataArrayList = new ArrayList<>();

    static {
        deliveryDataArrayList.add(new deliveryData("D001", "Gulshan, Dhaka", "Rahim Khan", "01711XXXXXX", LocalDate.now(), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("D002", "Banani, Dhaka", "Fatima Akter", "01712XXXXXX", LocalDate.now().plusDays(1), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("D003", "Mirpur, Dhaka", "Karim Ahmed", "01713XXXXXX", LocalDate.now().plusDays(2), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("D004", "Uttara, Dhaka", "Ayesha Begum", "01714XXXXXX", LocalDate.now().plusDays(1), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("D005", "Dhanmondi, Dhaka", "Jamal Uddin", "01715XXXXXX", LocalDate.now().plusDays(3), "PENDING"));

        deliveryDataArrayList.add(new deliveryData("C001", "Agrabad, Chittagong", "Mohammad Ali", "01811XXXXXX", LocalDate.now().plusDays(2), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("C002", "Nasirabad, Chittagong", "Sadia Islam", "01812XXXXXX", LocalDate.now().plusDays(1), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("C003", "Halishahar, Chittagong", "Abdul Kalam", "01813XXXXXX", LocalDate.now().plusDays(4), "PENDING"));

        deliveryDataArrayList.add(new deliveryData("S001", "Zindabazar, Sylhet", "Farhana Yasmin", "01911XXXXXX", LocalDate.now().plusDays(3), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("S002", "Upashahar, Sylhet", "Rafiqul Islam", "01912XXXXXX", LocalDate.now().plusDays(2), "PENDING"));

        deliveryDataArrayList.add(new deliveryData("K001", "Khalishpur, Khulna", "Nusrat Jahan", "01611XXXXXX", LocalDate.now().plusDays(1), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("K002", "Sonadanga, Khulna", "Shahidul Alam", "01612XXXXXX", LocalDate.now().plusDays(2), "PENDING"));

        deliveryDataArrayList.add(new deliveryData("R001", "Shaheb Bazar, Rajshahi", "Tasnim Rahman", "01511XXXXXX", LocalDate.now().plusDays(3), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("R002", "Boalia, Rajshahi", "Kamrul Hasan", "01512XXXXXX", LocalDate.now().plusDays(1), "PENDING"));

        deliveryDataArrayList.add(new deliveryData("B001", "Sadar Road, Barisal", "Jannatul Ferdous", "01411XXXXXX", LocalDate.now().plusDays(2), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("B002", "Nathullabad, Barisal", "Arif Hossain", "01412XXXXXX", LocalDate.now().plusDays(4), "PENDING"));

        deliveryDataArrayList.add(new deliveryData("M001", "Chawkbazar, Mymensingh", "Sabrina Akter", "01311XXXXXX", LocalDate.now().plusDays(1), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("M002", "Chorpara, Mymensingh", "Rashidul Karim", "01312XXXXXX", LocalDate.now().plusDays(3), "PENDING"));

        deliveryDataArrayList.add(new deliveryData("RNG001", "Mithapukur, Rangpur", "Sharmin Akter", "01211XXXXXX", LocalDate.now().plusDays(2), "PENDING"));
        deliveryDataArrayList.add(new deliveryData("RNG002", "Pirgachha, Rangpur", "Mizanur Rahman", "01212XXXXXX", LocalDate.now().plusDays(1), "PENDING"));
       }

    public static ObservableList<deliveryData> getDeliveryDataObservableList() {
        return FXCollections.observableArrayList(deliveryDataArrayList);
    }
}