package com.hash.hajjtracking.response.group;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.util.QRCodeUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


public class GroupData {

     private String gId;
     private String gCode;
     private String gName;
     private String gDesc;
     private String circleArea;
     boolean isActive;

     private String createdUserID;
     private String createdUserName;
     private String membersCount;
     private String QR;
     private String groupType;
     private String groupTypeName;
     private String currentStep;


     @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
     private Date createDate;


     public String getgId() {
         return gId;
     }

     public void setgId(String gId) {
         this.gId = gId;
     }

     public String getgCode() {
         return gCode;
     }

     public void setgCode(String gCode) {
         this.gCode = gCode;
     }

     public String getgName() {
         return gName;
     }

     public void setgName(String gName) {
         this.gName = gName;
     }

     public String getgDesc() {
         return gDesc;
     }

     public void setgDesc(String gDesc) {
         this.gDesc = gDesc;
     }

     public String getCircleArea() {
         return circleArea;
     }

     public void setCircleArea(String circleArea) {
         this.circleArea = circleArea;
     }

     public boolean isActive() {
         return isActive;
     }

     public void setActive(boolean active) {
         isActive = active;
     }

     public String getCreatedUserID() {
         return createdUserID;
     }

     public void setCreatedUserID(String createdUserID) {
         this.createdUserID = createdUserID;
     }

     public String getCreatedUserName() {
         return createdUserName;
     }

     public void setCreatedUserName(String createdUserName) {
         this.createdUserName = createdUserName;
     }

     public String getMembersCount() {
         return membersCount;
     }

     public void setMembersCount(String membersCount) {
         this.membersCount = membersCount;
     }

     public void setCreateDate(Date createDate) {
         this.createDate = createDate;
     }

    public void setQR(String QR) {
        this.QR = QR;
    }

    public String getQR() {
        return QR;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }

    public String getGroupType() {
        return groupType;
    }

    public String getGroupTypeName() {
        return groupTypeName;
    }

    public void setGroupTypeName(String groupTypeName) {
        this.groupTypeName = groupTypeName;
    }

    public String getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStep(String currentStep) {
        this.currentStep = currentStep;
    }

    public GroupData convertGroupData(TrackingGroup group){

        if (group == null) {
            throw new IllegalArgumentException("TrackingGroup is null");
        }

         GroupData data = new GroupData();

         data.setgId(String.valueOf(group.getG_id()));
         data.setgName(group.getgName());
         data.setgDesc(group.getgDesc());
         data.setgCode(group.getgCode());
         data.setActive(group.isActive());
         data.setCreatedUserID(String.valueOf(group.getCreatedUser().getId()));
         data.setCreatedUserName(group.getCreatedUser().getFirstName() +" "+group.getCreatedUser().getLastName());
         data.setCircleArea(String.valueOf(group.getCircleArea()));
         data.setMembersCount(String.valueOf(group.getGroupMembersList().size()));
         data.setCreateDate(group.getCreateDate());
         data.setGroupType(group.getgType());
         data.setCurrentStep(group.getgCurrentStep());



        Map<String, String> qrData = new HashMap<>();
        qrData.put("gCode", data.getgCode());
        qrData.put("gId", data.getgId());
        qrData.put("gName", data.getgName());
        String myQR = QRCodeUtil.generateQRCode(qrData);
        data.setQR(myQR);


        if (group.getgType().equalsIgnoreCase("1"))
            data.setGroupTypeName("حج");
        else if (group.getgType().equalsIgnoreCase("2"))
            data.setGroupTypeName("عمرة");

        return data;
        }

 }
