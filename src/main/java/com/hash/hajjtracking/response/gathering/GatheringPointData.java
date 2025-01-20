package com.hash.hajjtracking.response.gathering;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hash.hajjtracking.model.GatheringPoint;
import java.util.Date;




public class GatheringPointData {

     private String id;
     private String pName;
     private String pDescription;
     private String latitude;
     private String longitude;
    String confirmFlag;

     private String createdUserID;
     private String createdUserName;
     private String gCode;

     @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
     private Date gatheringDate;

     @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
     private Date createDate;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getpName() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

    public String getpDescription() {
        return pDescription;
    }

    public void setpDescription(String pDescription) {
        this.pDescription = pDescription;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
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

    public String getgCode() {
        return gCode;
    }

    public void setgCode(String gCode) {
        this.gCode = gCode;
    }

    public Date getGatheringDate() {
        return gatheringDate;
    }

    public void setGatheringDate(Date gatheringDate) {
        this.gatheringDate = gatheringDate;
    }


    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getConfirmFlag() {
        return confirmFlag;
    }

    public void setConfirmFlag(String confirmFlag) {
        this.confirmFlag = confirmFlag;
    }

    public GatheringPointData getGatheringData(GatheringPoint pointData){

        if (pointData==null){
            return null;
        }
        else if (pointData.getGatheringConfirmFlag()==1){
            return null;
        }


        String location = pointData.getLatLong();
        String[] lat_long = location.split(",");
        GatheringPointData data = new GatheringPointData();
        data.setId(String.valueOf(pointData.getId()));
        data.setpName(pointData.getpName());
        data.setpDescription(String.valueOf(pointData.getpDescription()));
        data.setgCode(pointData.getTrackGroup().getgCode());
        data.setConfirmFlag(String.valueOf(pointData.getGatheringConfirmFlag()));
        data.setCreatedUserID(String.valueOf(pointData.getUser().getId()));
        data.setCreatedUserName(pointData.getUser().getFirstName() +" "+pointData.getUser().getLastName());

        data.setCreateDate(pointData.getCreateDate());
        data.setGatheringDate(pointData.getGatheringDate());
        data.setLatitude(lat_long[0]);
        data.setLongitude(lat_long[1]);
        return data;
    }
 }
