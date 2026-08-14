package com.example.blooddonornetwork.Admin;

public class DonorModel {
    private String donorId;
    private String donorName;
    private String bloodGroup;
    private String mobile;
    private String city;
    private String address;
    private String imageUrl;

    public DonorModel() {
    }

    public DonorModel(String donorId,
                      String donorName,
                      String bloodGroup,
                      String mobile,
                      String city,
                      String address,
                      String imageUrl) {

        this.donorId = donorId;
        this.donorName = donorName;
        this.bloodGroup = bloodGroup;
        this.mobile = mobile;
        this.city = city;
        this.address = address;
        this.imageUrl = imageUrl;
    }

    public String getDonorId() {
        return donorId;
    }

    public String getDonorName() {
        return donorName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getMobile() {
        return mobile;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setDonorId(String donorId) {
        this.donorId = donorId;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
