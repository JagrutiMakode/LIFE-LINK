package com.example.blooddonornetwork;

public class DonorModel {

    String donorName;
    String bloodGroup;
    String city;
    String status;
    public DonorModel() {
    }
    public DonorModel(String name, String bloodGroup, String city, String status) {
        this.donorName = name;
        this.bloodGroup = bloodGroup;
        this.city = city;
        this.status = status;
    }

    public String getDonorName()
    {
        return donorName;
    }

    public String getBloodGroup()
    {
        return bloodGroup;
    }

    public String getCity()
    {
        return city;
    }

    public String getStatus()
    {
        return status;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}