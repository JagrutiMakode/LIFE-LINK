package com.example.blooddonornetwork.Admin;


public class BloodRequestModel {


    String requestId;
    String patientName;
    String bloodGroup;
    String hospital;
    String city;
    String units;
    String status;
    String requestDate;
    String mobile;

    public BloodRequestModel() {

    }



    public BloodRequestModel(String requestId,
                             String patientName,
                             String bloodGroup,
                             String hospital,
                             String city,
                             String units,
                             String status,
                             String requestDate,
                             String mobile) {


        this.requestId = requestId;
        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.hospital = hospital;
        this.city = city;
        this.units = units;
        this.status = status;
        this.requestDate = requestDate;
        this.mobile = mobile;

    }



    public String getRequestId() {
        return requestId;
    }


    public String getPatientName() {
        return patientName;
    }


    public String getBloodGroup() {
        return bloodGroup;
    }


    public String getHospital() {
        return hospital;
    }


    public String getCity() {
        return city;
    }


    public String getUnits() {
        return units;
    }


    public String getStatus() {
        return status;
    }


    public String getRequestDate() {
        return requestDate;
    }


    public String getMobile() {
        return mobile;
    }



    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }


    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }


    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }


    public void setHospital(String hospital) {
        this.hospital = hospital;
    }


    public void setCity(String city) {
        this.city = city;
    }


    public void setUnits(String units) {
        this.units = units;
    }


    public void setStatus(String status) {
        this.status = status;
    }


    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }


    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

}