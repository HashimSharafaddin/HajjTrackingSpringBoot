package com.hash.hajjtracking.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;

import java.util.Date;


public class AddGatheringPointRequest extends  BaseRequest{


    private String gatheringPointId;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "description is required")
    private String desc;

    private String gCode;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date gatherDate;


    private String confirmFlag;


    public String getGatheringPointId() {
        return gatheringPointId;
    }

    public void setGatheringPointId(String gatheringPointId) {
        this.gatheringPointId = gatheringPointId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getgCode() {
        return gCode;
    }

    public void setgCode(String gCode) {
        this.gCode = gCode;
    }

    public Date getGatherDate() {
        return gatherDate;
    }

    public void setGatherDate(Date gatherDate) {
        this.gatherDate = gatherDate;
    }

    public String getConfirmFlag() {
        return confirmFlag;
    }

    public void setConfirmFlag(String confirmFlag) {
        this.confirmFlag = confirmFlag;
    }



}
