package com.hash.hajjtracking.response.track;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hash.hajjtracking.model.GpsPoint;
import com.hash.hajjtracking.model.GroupMembers;
import com.hash.hajjtracking.util.GeoFenceUtil;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;


public class GroupDtl {

     private String memberId;
     private String userImg;
     boolean isOnline;
     private String userID;
     private String userName;
     private String latitude;
     private String longitude;
     private String pointDesc;
     private String isInsideCircleFlag;
     private String age;
     private String gender;
     private String mobile;
     private String batteryLevel;
     private String creatorFlag;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date gpsDate;


     public String getMemberId() {
         return memberId;
     }

     public void setMemberId(String memberId) {
         this.memberId = memberId;
     }

     public String getUserImg() {
         return userImg;
     }

     public void setUserImg(String userImg) {
         this.userImg = userImg;
     }

     public String getPointDesc() {
         return pointDesc;
     }

     public void setPointDesc(String pointDesc) {
         this.pointDesc = pointDesc;
     }



     public boolean isOnline() {
         return isOnline;
     }

     public void setOnline(boolean online) {
         isOnline = online;
     }

     public String getUserID() {
         return userID;
     }

     public void setUserID(String userID) {
         this.userID = userID;
     }

     public String getUserName() {
         return userName;
     }

     public void setUserName(String userName) {
         this.userName = userName;
     }



     public Date getGpsDate() {
         return gpsDate;
     }

     public void setGpsDate(Date gpsDate) {
         this.gpsDate = gpsDate;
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


    public String getIsInsideCircleFlag() {
        return isInsideCircleFlag;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getCreatorFlag() {
        return creatorFlag;
    }

    public void setCreatorFlag(String creatorFlag) {
        this.creatorFlag = creatorFlag;
    }

    public void setIsInsideCircleFlag(String isInsideCircleFlag) {
        this.isInsideCircleFlag = isInsideCircleFlag;
    }


    public String getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(String batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public GroupDtl convertGroupData(GroupMembers groupMembers, GpsPoint circleLocation){

         String circleArea = groupMembers.getTrackGroup().getCircleArea()+"";
         String [] cLocation  = circleLocation.getLatLong().split(",");
         String  bLevel  = String.valueOf(groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getBatteryLevel());

        String location = groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getLatLong();
        String desc = groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getPointDescription();
        Date date = groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getGpsDate();
        String[] lat_long = location.split(",");

           GroupDtl dtl = new GroupDtl();
           dtl.setMemberId(String.valueOf(groupMembers.getId()));
           dtl.setUserID(String.valueOf(groupMembers.getUser().getId()));
           dtl.setUserName(groupMembers.getUser().getFirstName() +" "+groupMembers.getUser().getLastName());
           dtl.setAge(String.valueOf(groupMembers.getUser().getAge()));
           dtl.setGender(String.valueOf(groupMembers.getUser().getGender()));
           dtl.setMobile(groupMembers.getUser().getMobile());
           dtl.setCreatorFlag(groupMembers.isCreator()?"1":"0");
           dtl.setUserImg("");
           dtl.setPointDesc(desc);
           dtl.setBatteryLevel(bLevel);
           dtl.setGpsDate(date);
           dtl.setLatitude(lat_long[0]);
           dtl.setLongitude(lat_long[1]);
           dtl.setOnline(calculateDurationInMinutes(date) < 10);


           boolean insideCircle = GeoFenceUtil.isWithinGeofence(
                   Double.parseDouble(cLocation[0]),
                   Double.parseDouble(cLocation[1]),
                   Double.parseDouble(lat_long[0]),
                   Double.parseDouble(lat_long[1]),
                   Double.parseDouble(circleArea));

        dtl.setIsInsideCircleFlag(insideCircle?"1":"0");

        return dtl;
     }





    public GroupDtl convertMembersOnlyData(GroupMembers groupMembers){
        String location = groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getLatLong();
        String desc = groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getPointDescription();
        Date date = groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getGpsDate();
        String[] lat_long = location.split(",");
        String  bLevel  = String.valueOf(groupMembers.getGpsPointList().get(groupMembers.getGpsPointList().size()-1).getBatteryLevel());

        GroupDtl dtl = new GroupDtl();
        dtl.setMemberId(String.valueOf(groupMembers.getId()));  
        dtl.setUserID(String.valueOf(groupMembers.getUser().getId()));
        dtl.setUserName(groupMembers.getUser().getFirstName() +" "+groupMembers.getUser().getLastName());
        dtl.setAge(String.valueOf(groupMembers.getUser().getAge()));
        dtl.setGender(String.valueOf(groupMembers.getUser().getGender()));
        dtl.setMobile(groupMembers.getUser().getMobile());
        dtl.setCreatorFlag(groupMembers.isCreator()?"1":"0");
        dtl.setUserImg("");
        dtl.setPointDesc(desc);
        dtl.setGpsDate(date);
        dtl.setBatteryLevel(bLevel);
        dtl.setLatitude(lat_long[0]);
        dtl.setLongitude(lat_long[1]);
        dtl.setOnline(calculateDurationInMinutes(date) < 10);
        return dtl;
    }



    public long calculateDurationInMinutes(Date gpsDate) {
        if (gpsDate == null) {throw new IllegalArgumentException("Date cannot be null");}
        // Convert Date to Instant
        Instant gpsInstant = gpsDate.toInstant();
        Instant nowInstant = Instant.now();
        // Calculate the duration
        Duration duration = Duration.between(gpsInstant, nowInstant);
        // Return the difference in minutes
        return duration.toMinutes();
    }


}
