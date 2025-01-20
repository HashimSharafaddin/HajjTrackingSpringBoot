package com.hash.hajjtracking.response.track;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hash.hajjtracking.response.gathering.GatheringPointData;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CurrentLocationsResponse {

    @JsonProperty("groupCircle")
    private GroupCircle groupCircle;

    @JsonProperty("members")
    private List<GroupDtl> groupDtls;

    @JsonProperty("gatheringPoint")
    private GatheringPointData geGatheringPointData;

    @JsonProperty("unreadMessages")
    private String unreadMessages;


    public CurrentLocationsResponse(GroupCircle groupData,
                                    List<GroupDtl> groupDtls,
                                    GatheringPointData geGatheringPointData ,
                                    String unreadMessages) {
        this.groupCircle = groupData;
        this.groupDtls = groupDtls;
        this.geGatheringPointData = geGatheringPointData;
        this.unreadMessages = unreadMessages;
    }

}