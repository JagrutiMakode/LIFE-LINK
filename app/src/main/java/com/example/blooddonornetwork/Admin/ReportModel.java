package com.example.blooddonornetwork.Admin;

public class ReportModel {

    String patientName;
    String bloodGroup;
    String reportType;
    String hospital;
    String city;
    String mobile;
    String status;
    String requestDate;

    public ReportModel() {
    }

    public ReportModel(String patientName,
                       String bloodGroup,
                       String reportType,
                       String hospital,
                       String city,
                       String mobile,
                       String status,
                       String requestDate) {

        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.reportType = reportType;
        this.hospital = hospital;
        this.city = city;
        this.mobile = mobile;
        this.status = status;
        this.requestDate = requestDate;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getReportType() {
        return reportType;
    }

    public String getHospital() {
        return hospital;
    }

    public String getCity() {
        return city;
    }

    public String getMobile() {
        return mobile;
    }

    public String getStatus() {
        return status;
    }

    public String getRequestDate() {
        return requestDate;
    }
}