package com.hash.hajjtracking.request;

import jakarta.validation.constraints.NotBlank;

public class BaseRequest {


    private String userId;

    @NotBlank(message = "latLong is required")
    private String latLong;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }


    public String getLatLong() {
        return latLong;
    }

    public void setLatLong(String latLong) {
        this.latLong = latLong;
    }
}
