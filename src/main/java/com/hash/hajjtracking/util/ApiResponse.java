package com.hash.hajjtracking.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL) // Excludes null fields from JSON
public class ApiResponse<T> {


    @JsonProperty("Data")
    private T data;

    @JsonProperty("_status")
    private ApiResult result;



    // Constructor
    public ApiResponse( ApiResult result, T data) {
        this.result = result;
        this.data = data;
    }


    public ApiResult getResult() {
        return result;
    }

    public void setResult(ApiResult result) {
        this.result = result;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
