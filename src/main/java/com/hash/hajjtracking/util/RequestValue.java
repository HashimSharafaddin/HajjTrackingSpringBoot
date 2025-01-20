package com.hash.hajjtracking.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RequestValue<T> {
    private T value;

    @JsonCreator
//    public RequestValue(@JsonProperty("body") T value) {
//        this.value = value;
//    }
    public RequestValue(@JsonProperty("Value") T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}
