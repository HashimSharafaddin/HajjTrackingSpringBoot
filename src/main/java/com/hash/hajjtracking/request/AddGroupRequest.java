package com.hash.hajjtracking.request;

import jakarta.validation.constraints.NotBlank;


public class AddGroupRequest extends  BaseRequest{


    private String gCode;

    @NotBlank(message = "email is required")
    private String gName;

    @NotBlank(message = "description is required")
    private String gDesc;

    @NotBlank(message = "circleArea is required")
    private String circleArea;

    @NotBlank(message = "gId is required")
    private String gId;

    @NotBlank(message = "groupType is required")
    private String groupType;

    @NotBlank(message = "currentStep is required")
    private String currentStep;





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



    public String getgCode() {
        return gCode;
    }

    public void setgCode(String gCode) {
        this.gCode = gCode;
    }

    public String getgId() {
        return gId;
    }

    public void setgId(String gId) {
        this.gId = gId;
    }


    public String getGroupType() {
        return groupType;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }


    public String getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStep(String currentStep) {
        this.currentStep = currentStep;
    }
}
