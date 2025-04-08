package com.hash.hajjtracking.service.groups;

import com.hash.hajjtracking.model.GpsPoint;
import com.hash.hajjtracking.model.GroupMembers;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.model.User;
import com.hash.hajjtracking.repository.GatheringPointsRepository;
import com.hash.hajjtracking.repository.GroupsRepository;
import com.hash.hajjtracking.repository.MembersRepository;
import com.hash.hajjtracking.repository.UserRepository;
import com.hash.hajjtracking.request.AddGroupRequest;
import com.hash.hajjtracking.response.group.GroupData;
import com.hash.hajjtracking.response.group.GroupDataResponse;
import com.hash.hajjtracking.response.track.CurrentLocationsResponse;
import com.hash.hajjtracking.response.track.GroupDtl;
import com.hash.hajjtracking.util.ApiResponse;
import com.hash.hajjtracking.util.ApiResult;
import com.hash.hajjtracking.util.Constants;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class GroupsService {


    private final GroupsRepository groupsRepository;
    private final MembersRepository membersRepository;
    private final UserRepository userRepository;
//    private GatheringPointsRepository gatheringPointsRepository;


    @Autowired
    public GroupsService(GroupsRepository repository,
                         MembersRepository membersRepository,
//                         GatheringPointsRepository gatheringPointsRepository,
                         UserRepository userRepository) {
        super();
        this.groupsRepository = repository;
        this.membersRepository = membersRepository;
        this.userRepository = userRepository;
//        this.gatheringPointsRepository = gatheringPointsRepository;
    }


    public ApiResponse<GroupDataResponse> addNewGroup(AddGroupRequest request) {
        ApiResponse<GroupDataResponse> response;
        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        if (request.getgName()==null||request.getgName().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field group name is required", false), null );
            return response;
        }

        if (request.getCircleArea()==null||request.getCircleArea().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field CircleArea is required", false), null );
            return response;
        }


        User user = userRepository.findById(Long.parseLong((request.getUserId())))
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));


        if (groupsRepository.findByCreatedUser(user).isPresent()){
             ApiResult result = new ApiResult(Constants.noGroupErrNo,"User already has created a group", false);
             response = new ApiResponse<>( result, null );
             return response;
        }

        GroupMembers existedMember = membersRepository.findByUser(user);
        if (existedMember!=null){
            response = new ApiResponse<>(new ApiResult(Constants.userAlreadyInGroupErrNo, "User already inside a group", false), null );
            return response;
        }


        String code = UUID.randomUUID()+"_"+user.getId() + "_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        TrackingGroup group = new TrackingGroup();
        group.setActive(true);
        group.setCreatedUser(user);
        group.setgName(request.getgName());
        group.setgDesc(request.getgDesc());
        group.setCircleArea(Integer.parseInt(request.getCircleArea()));
        group.setgCode(code);
        group.setCreateDate(new Date());
        group.setgType(request.getGroupType());
        group.setgCurrentStep("1");
        TrackingGroup savedGroup = groupsRepository.save(group);

        GroupMembers members = new GroupMembers();
        members.setCreator(true);
        members.setUser(user);
        members.setJoinDate(new Date());
        members.setTrackGroup(savedGroup);

        GroupMembers savedMember = membersRepository.save(members);

        GpsPoint point = new GpsPoint();
        point.setPointDescription("");
        point.setLatLong(request.getLatLong());
        point.setGpsDate(new Date());
        point.setUser(user);
        point.setTrackGroup(group);
        point.setMemberID(savedMember);
        savedMember.addGpsPoint(point);

        GroupData data = new GroupData().convertGroupData(savedGroup);
        GroupDataResponse dataResponse = new GroupDataResponse(data, new ArrayList<>());
        ApiResult result = new ApiResult(Constants.successErrNo,"group Added successfully", true);
        response = new ApiResponse<>( result, dataResponse);
        return response;
    }



///////////////////////////////////////////////////////////////////////////////////////////////////////

    public ApiResponse<GroupDataResponse> joinGroup(AddGroupRequest request) {
        ApiResponse<GroupDataResponse> response;

        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        User user = userRepository.findById(Long.parseLong((request.getUserId())))
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));

        if (groupsRepository.findByCreatedUser(user).isPresent()){
            response = new ApiResponse<>(new ApiResult(Constants.userAlreadyInGroupErrNo,
                    "User already created a group", false), null );
            return response;
        }

        TrackingGroup group =  groupsRepository.findBygCode(request.getgCode());

        if (group == null ) {
            ApiResult result = new ApiResult(Constants.noGroupErrNo,"Invalid group", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        GroupMembers existedMember = membersRepository.findByUser(user);
        if (existedMember!=null){
            response = new ApiResponse<>(new ApiResult(Constants.userAlreadyInGroupErrNo,
                    "User already inside a group", false), null );
            return response;
        }


        GroupMembers members = new GroupMembers();
        members.setCreator(false);
        members.setUser(user);
        members.setJoinDate(new Date());
        members.setTrackGroup(group);

        GroupMembers savedMember = membersRepository.save(members);

        GpsPoint point = new GpsPoint();
        point.setPointDescription("");
        point.setLatLong(request.getLatLong());
        point.setGpsDate(new Date());
        point.setUser(user);
        point.setTrackGroup(group);
        point.setMemberID(savedMember);
        savedMember.addGpsPoint(point);

        GroupData data = new GroupData().convertGroupData(savedMember.getTrackGroup());
        List<GroupDtl> dtls = groupDtlList(group.getGroupMembersList(), user);

        GroupDataResponse dataResponse = new GroupDataResponse(data, dtls);
        response = new ApiResponse<>( new ApiResult(Constants.successErrNo,"joined group successfully", true), dataResponse);
        return response;
    }

/////////////////////////////////////////////////////////////////////////////


    //    editGroup
    public ApiResponse<GroupDataResponse> updateTrackingGroup(AddGroupRequest request) {
        ApiResponse<GroupDataResponse> response;

        if (request.getgCode()==null||request.getgCode().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field gCode is required", false), null );
            return response;
        }

        TrackingGroup existingGroup = groupsRepository.findBygCode(request.getgCode());
        if (existingGroup == null) {
            response = new ApiResponse<>(new ApiResult(Constants.noGroupErrNo,
                    "Tracking Group not found with gCode", false), null );
            return response;
        }


        if (request.getgName()!=null){
            existingGroup.setgName(request.getgName());
        }
        if (request.getgDesc()!=null){
            existingGroup.setgDesc(request.getgDesc());
        }
        if (request.getCircleArea()!=null){
            existingGroup.setCircleArea(Integer.parseInt(request.getCircleArea()));
        }
        if (request.getCurrentStep()!=null){
            existingGroup.setgCurrentStep(request.getCurrentStep());
        }

        TrackingGroup savedGroup =  groupsRepository.save(existingGroup);

        GroupData data = new GroupData().convertGroupData(savedGroup);
        GroupDataResponse dataResponse = new GroupDataResponse(data, new ArrayList<>());
        response = new ApiResponse<>( new ApiResult(Constants.successErrNo,"group updated successfully", true), dataResponse);
        return response;
    }
///////////////////////////////////////////////////////////////////////////////////////////////////////


    public ApiResponse<GroupDataResponse> getGroupInfo(AddGroupRequest request) {
        ApiResponse<GroupDataResponse> response;

        if (request.getgCode()==null||request.getgCode().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field g code is required", false), null );
            return response;
        }

        User user = userRepository.findById(Long.parseLong((request.getUserId())))
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));

        TrackingGroup group =  groupsRepository.findBygCode(request.getgCode());

        GroupData data = new GroupData().convertGroupData(group);
        List<GroupDtl> dtls = groupDtlList(group.getGroupMembersList(), user);

        GroupDataResponse dataResponse = new GroupDataResponse(data, dtls);
        ApiResult result = new ApiResult(Constants.successErrNo,"successfully", true);
        response = new ApiResponse<>( result, dataResponse);
        return response;


    }





///////////////////////////////////////////////////////////////////////////////////////////////////////


    @Transactional
    public ApiResponse<GroupDataResponse> deleteGroup(AddGroupRequest request) {
        ApiResponse<GroupDataResponse> response;

        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        if (request.getgCode()==null||request.getgCode().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field gCode is required", false), null );
            return response;
        }

        User user = userRepository.findById(Long.parseLong((request.getUserId()))).orElseThrow(() ->
                new RuntimeException("User with ID " + request.getUserId() + " not found"));

        TrackingGroup group =  groupsRepository.findBygCode(request.getgCode());

        if (group==null){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "group is not found", false), null );
            return response;
        }

        if (!group.getCreatedUser().equals(user)){
            throw new RuntimeException("not created User");
        }

        membersRepository.deleteGroupMembersByTrackGroup(group);
        groupsRepository.deleteGatherPointByGCode(request.getgCode());
        groupsRepository.deleteGroupMessagesByGCode(request.getgCode());
        groupsRepository.deleteTrackingGroupByGCode(request.getgCode());

        response = new ApiResponse<>( new ApiResult(Constants.successErrNo,"group deleted successfully", true), null);
        return response;
    }


    @Transactional
    public ApiResponse<GroupDataResponse> exitGroup(AddGroupRequest request) {
        ApiResponse<GroupDataResponse> response;

        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        if (request.getgCode()==null||request.getgCode().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field gCode is required", false), null );
            return response;
        }

        User user = userRepository.findById(Long.parseLong((request.getUserId())))
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));

        GroupMembers existedMember = membersRepository.findByUser(user);
        if (existedMember==null){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo, "User is not inside a group", false), null );
            return response;
        }

        membersRepository.deleteGpsPointByMemberId(existedMember.getId());
        membersRepository.deleteMessagesMemberId(existedMember.getId(), existedMember.getId());
        membersRepository.deleteGroupMembersById(existedMember.getId());
//        membersRepository.deleteGroupMembersByUser(user);

        response = new ApiResponse<>( new ApiResult(Constants.successErrNo,"Exited from group successfully", true), null);
        return response;
    }




    List<GroupDtl> groupDtlList(List<GroupMembers> membersList, User user){
        List<GroupDtl> groupDtls = new ArrayList<>();
        for (GroupMembers groupMembers : membersList) {
            GroupDtl dtl = new GroupDtl().convertMembersOnlyData(groupMembers);
            if (groupMembers.getUser()!=user)
                groupDtls.add(dtl);
        }
        return groupDtls;
    }


}
