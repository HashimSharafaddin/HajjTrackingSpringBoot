package com.hash.hajjtracking.request;

public class SaveGpsPointRequest extends BaseRequest{


    private String gCode;
    private String pointDesc;
    private String batLevel;



    public String getPointDesc() {
        return pointDesc;
    }

    public void setPointDesc(String pointDesc) {
        this.pointDesc = pointDesc;
    }
    

    public String getgCode() {
        return gCode;
    }

    public void setgCode(String gCode) {
        this.gCode = gCode;
    }

    public String getBatLevel() {
        if (batLevel==null)
            return "100";
        return batLevel;
    }

    public void setBatLevel(String batLevel) {
        this.batLevel = batLevel;
    }
}
