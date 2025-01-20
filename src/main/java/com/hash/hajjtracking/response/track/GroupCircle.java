package com.hash.hajjtracking.response.track;

import com.hash.hajjtracking.model.GpsPoint;
import com.hash.hajjtracking.model.TrackingGroup;


public class GroupCircle {

//     private String gId;
     private String gCode;
     private String gName;
     private String circleArea;
     private String latitude;
     private String longitude;
     private String groupType;
     private String groupTypeName;
     private String currentStep;
     private String membersCount;


    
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



     public String getCircleArea() {
         return circleArea;
     }

     public void setCircleArea(String circleArea) {
         this.circleArea = circleArea;
     }



     public String getMembersCount() {
         return membersCount;
     }

     public void setMembersCount(String membersCount) {
         this.membersCount = membersCount;
     }



    public void setGroupType(String groupType) {
        this.groupType = groupType;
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

    public String getGroupType() {
        return groupType;
    }

    public String getGroupTypeName() {
        return groupTypeName;
    }

    public GroupCircle convertGroupData(TrackingGroup group, GpsPoint point){
         String location = point.getLatLong();
         String[] lat_long = location.split(",");

           GroupCircle data = new GroupCircle();
           data.setgName(group.getgName());
           data.setgCode(group.getgCode());
           data.setGroupType(group.getgType());
           data.setCurrentStep(group.getgCurrentStep());
           if (group.getgType().equalsIgnoreCase("1"))
               data.setGroupTypeName("حج");
           else if (group.getgType().equalsIgnoreCase("2"))
                data.setGroupTypeName("عمرة");


            data.setCircleArea(String.valueOf(group.getCircleArea()));
            data.setMembersCount(String.valueOf(group.getGroupMembersList().size()));
            data.setLatitude(lat_long[0]);
            data.setLongitude(lat_long[1]);
            return data;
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
}
