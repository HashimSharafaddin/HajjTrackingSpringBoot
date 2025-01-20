package com.hash.hajjtracking.response.messages;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hash.hajjtracking.response.group.GroupData;
import com.hash.hajjtracking.response.track.GroupDtl;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessagesResponse {


    @JsonProperty("messagesList")
    private List<MessageData> msgList;


    public MessagesResponse(List<MessageData> msgList ) {
        this.msgList = msgList;
    }



}