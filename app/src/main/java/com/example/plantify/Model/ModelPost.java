package com.example.plantify.Model;


public class ModelPost {


    public ModelPost(String pId, String pTitle, String uEmail, String pDesc, String pTime, String pImage, String uName, String pLikes, String pComments,String pfullusername) {
        this.pId = pId;
        this.pTitle = pTitle;
       // this.pfullusername=pfullusername;
        this.uEmail = uEmail;
        this.pDesc = pDesc;
        this.pTime = pTime;
        this.pImage = pImage;
        this.uName = uName;
        this.pLikes = pLikes;
        this.pComments = pComments;


    }

    public String getpId() {
        return pId;
    }

    public void setpId(String pId) {
        this.pId = pId;
    }

    public String getpTitle() {
        return pTitle;
    }


   //checkpoint1
//    public String getpfullusername() {return pfullusername;}


    public void setpTitle(String pTitle) {
        this.pTitle = pTitle;
    }

   // public void setPfullusername(String pfullusername){this.pfullusername=pfullusername;}
    public String getuEmail() {
        return uEmail;
    }

    public void setuEmail(String uEmail) {
        this.uEmail = uEmail;
    }

    public String getpDesc() {
        return pDesc;
    }

    public void setpDesc(String pDesc) {
        this.pDesc = pDesc;
    }

    public String getpTime() {
        return pTime;
    }

    public void setpTime(String pTime) {
        this.pTime = pTime;
    }

    public String getpImage() {
        return pImage;
    }

    public void setpImage(String pImage) {
        this.pImage = pImage;
    }

    public String getuName() {
        return uName;
    }


    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getpLikes() {
        return pLikes;
    }

    public void setpLikes(String pLikes) {
        this.pLikes = pLikes;
    }

    public String getpComments() {
        return pComments;
    }

    public void setpComments(String pComments) {
        this.pComments = pComments;
    }

    String pId;
    String pTitle,uEmail,pfullusername;
    String pDesc;
    String pTime;
    String pImage;
    String pLikes,pComments;

String uName;
    public ModelPost() {
        super();
    }



}
