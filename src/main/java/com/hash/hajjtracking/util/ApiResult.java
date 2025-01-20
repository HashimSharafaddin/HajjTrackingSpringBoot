package com.hash.hajjtracking.util;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL) // Excludes null fields from JSON
public class ApiResult {

    @JsonProperty("success")
    boolean success;

    int errorNo;
    String errorMsg;


    public ApiResult(int errorNo, String errorMsg, boolean success) {
        this.errorNo = errorNo;
        this.errorMsg = errorMsg;
        this.success = success;
    }

    public int getErrorNo() {
        return errorNo;
    }

    public void setErrorNo(int errorNo) {
        this.errorNo = errorNo;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }


    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
