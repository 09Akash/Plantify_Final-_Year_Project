package com.example.plantify.Model;


public class ModelUser {
    String fullName,gender,email,dob,mobile,DisplayPics;

    //edited yt
    public ModelUser(){

    }

    public ModelUser(String fullName, String gender, String email, String dob, String mobile,String DisplayPics,String fullusername) {
        this.fullName = fullName;
        this.gender = gender;
        this.email = email;
        this.dob = dob;
        this.mobile = mobile;
        this.DisplayPics= DisplayPics;

    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getDisplayPics() {
        return DisplayPics;
    }

    public void setDisplayPics(String displayPics) {
        DisplayPics = displayPics;
    }




}
