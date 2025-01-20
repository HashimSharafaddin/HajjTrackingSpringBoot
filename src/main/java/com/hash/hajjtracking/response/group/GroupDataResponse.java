package com.hash.hajjtracking.response.group;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hash.hajjtracking.response.track.GroupDtl;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GroupDataResponse {



    @JsonProperty("groupData")
    private GroupData groupData;

    @JsonProperty("groupMembers")
    private List<GroupDtl> groupDtls;


    public GroupDataResponse(GroupData groupData, List<GroupDtl> groupDtls ) {
        this.groupData = groupData;
        this.groupDtls = groupDtls;
    }



}