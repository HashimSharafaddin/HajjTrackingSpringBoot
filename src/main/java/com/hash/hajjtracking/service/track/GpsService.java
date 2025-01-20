package com.hash.hajjtracking.service.track;

import com.hash.hajjtracking.model.*;
import com.hash.hajjtracking.repository.*;
import com.hash.hajjtracking.request.SaveGpsPointRequest;
import com.hash.hajjtracking.response.gathering.GatheringPointData;
import com.hash.hajjtracking.response.track.CurrentLocationsResponse;
import com.hash.hajjtracking.response.track.GroupDtl;
import com.hash.hajjtracking.response.track.GroupCircle;
import com.hash.hajjtracking.util.ApiResponse;
import com.hash.hajjtracking.util.ApiResult;
import com.hash.hajjtracking.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class GpsService {

    private GroupsRepository groupsRepository;
    private MembersRepository membersRepository;
    private UserRepository userRepository;
    private TrackingRepository gpsRepository;
    private GatheringPointsRepository gatheringPointsRepository;

    @Autowired
    public GpsService(GroupsRepository repository,
                      MembersRepository membersRepository,
                      TrackingRepository gpsRepository,
                      GatheringPointsRepository gatheringPointsRepository,
                      UserRepository userRepository) {
        super();
        this.groupsRepository = repository;
        this.membersRepository = membersRepository;
        this.userRepository = userRepository;
        this.gatheringPointsRepository = gatheringPointsRepository;
        this.gpsRepository = gpsRepository;
    }





    @Transactional
    public ApiResponse<CurrentLocationsResponse> saveGpsPoint(SaveGpsPointRequest request) {
        ApiResponse<CurrentLocationsResponse> response;

        User user = userRepository.findById(Long.parseLong((request.getUserId())))
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));


        TrackingGroup group = groupsRepository.findBygCode(request.getgCode());
        if (group==null){
            ApiResult result = new ApiResult(Constants.noGroupErrNo,"no group", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        GroupMembers members = membersRepository.findByUser(user);
        if (members==null){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"not found user as member", false);
            response = new ApiResponse<>( result, null );
            return response;
        }


        GroupMembers createdGroupMember = membersRepository.findByUser(group.getCreatedUser());
        GpsPoint point = gpsRepository.findGpsPointByUserAndTrackGroup(user.getId(),group.getG_id());
        if (point==null){
            point = new GpsPoint();
        }

        point.setPointDescription(request.getPointDesc());
        point.setLatLong(request.getLatLong());
        point.setBatteryLevel(Integer.parseInt(request.getBatLevel()));
        point.setUser(user);
        point.setTrackGroup(group);
        point.setGpsDate(new Date());
        point.setMemberID(members);


        gpsRepository.save(point);

        GpsPoint creatorGpsPoint = createdGroupMember.getGpsPointList().get(createdGroupMember.getGpsPointList().size()-1);


        GatheringPoint gatheringPoint = gatheringPointsRepository.findByTrackGroup(group);

        GroupCircle mst = new GroupCircle().convertGroupData(group, creatorGpsPoint);
        List<GroupDtl> dtls = groupDtlList(group.getGroupMembersList(), creatorGpsPoint , user);
        GatheringPointData pointData = new GatheringPointData().getGatheringData(gatheringPoint);
        String unReadMsg = String.valueOf(countMessagesWithStatus(members.getReceivedMessages()));

        CurrentLocationsResponse dataResponse = new CurrentLocationsResponse(mst,dtls, pointData, unReadMsg);

        ApiResult result = new ApiResult(Constants.successErrNo,"success", true);
        response = new ApiResponse<>( result, dataResponse);
        return response;
    }



    public long countMessagesWithStatus(List<GroupMessages> messages) {
        return messages.stream().filter(message -> message.getMsgStatus() == 0).count();
    }


    List<GroupDtl> groupDtlList(List<GroupMembers> pointList,  GpsPoint circleLocation, User user){
        List<GroupDtl> groupDtls = new ArrayList<>();
        for (GroupMembers groupMembers : pointList) {
            GroupDtl dtl = new GroupDtl().convertGroupData(groupMembers, circleLocation);
            if (groupMembers.getUser()!=user)
                groupDtls.add(dtl);
        }
        return groupDtls;
    }



}

