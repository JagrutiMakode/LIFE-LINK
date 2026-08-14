package com.example.blooddonornetwork;

public class UserModel {

    private String uid;
    private String fullName;
    private String email;
    private String mobile;
    private String bloodGroup;
    private String city;
    private String gender;
    private String dob;
    private String address;
    private String state;
    private String bio;
    private String loginType;

    private boolean isVerified;
    private boolean profileCompleted;

    private long createdAt;
    private long updatedAt;

    private String password;
    private String photo;

    public UserModel() {
    }


    public UserModel(String uid,
                     String fullName,
                     String email,
                     String mobile,
                     String bloodGroup,
                     String city,
                     String gender,
                     String dob,
                     String address,
                     String state,
                     String bio,
                     String loginType,
                     boolean isVerified,
                     boolean profileCompleted,
                     long createdAt,
                     long updatedAt) {

        this.uid = uid;
        this.fullName = fullName;
        this.email = email;
        this.mobile = mobile;
        this.bloodGroup = bloodGroup;
        this.city = city;
        this.gender = gender;
        this.dob = dob;
        this.address = address;
        this.state = state;
        this.bio = bio;
        this.loginType = loginType;
        this.isVerified = isVerified;
        this.profileCompleted = profileCompleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }


    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }


    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }


    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }


    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }


    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }


    public String getLoginType() {
        return loginType;
    }

    public void setLoginType(String loginType) {
        this.loginType = loginType;
    }


    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }
    public void setIsVerified(boolean isVerified) {
        this.isVerified = isVerified;
    }



    public boolean isProfileCompleted() {
        return profileCompleted;
    }

    public void setProfileCompleted(boolean profileCompleted) {
        this.profileCompleted = profileCompleted;
    }


    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }


    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }


    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}