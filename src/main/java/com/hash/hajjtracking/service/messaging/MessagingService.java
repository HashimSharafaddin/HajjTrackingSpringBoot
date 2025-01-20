package com.hash.hajjtracking.service.messaging;

import com.hash.hajjtracking.model.*;
import com.hash.hajjtracking.repository.GroupsRepository;
import com.hash.hajjtracking.repository.MembersRepository;
import com.hash.hajjtracking.repository.MessagingRepository;
import com.hash.hajjtracking.repository.UserRepository;
import com.hash.hajjtracking.request.SendMessageRequest;
import com.hash.hajjtracking.response.messages.MessageData;
import com.hash.hajjtracking.response.messages.MessagesResponse;
import com.hash.hajjtracking.response.track.GroupDtl;
import com.hash.hajjtracking.util.ApiResponse;
import com.hash.hajjtracking.util.ApiResult;
import com.hash.hajjtracking.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
public class MessagingService {

    private final GroupsRepository groupsRepository;
    private UserRepository userRepository;
    private MembersRepository membersRepository;
    private MessagingRepository messagingRepository;


    @Autowired
    public MessagingService(GroupsRepository repository,
                            MessagingRepository messagingRepository,
                            MembersRepository membersRepository,
                            UserRepository userRepository) {
        super();
        this.groupsRepository = repository;
        this.userRepository = userRepository;
        this.messagingRepository = messagingRepository;
        this.membersRepository = membersRepository;
     }





    public ApiResponse<MessagesResponse> getUserMessages(SendMessageRequest request) {
        ApiResponse<MessagesResponse> response;

        if (request.getgCode()==null||request.getgCode().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field group code is required", false), null );
            return response;
        }
        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        User user = userRepository.findById(Long.parseLong((request.getUserId())))
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));


        TrackingGroup group =  groupsRepository.findBygCode(request.getgCode());
        if (group==null){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"group is not exist", false);
            response = new ApiResponse<>( result, null );
            return response;
        }


        GroupMembers member = membersRepository.findByUser(user);
        if (member==null){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"not found user as member", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        if (member.getTrackGroup()!=group){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"user is not a member of this group", false);
            response = new ApiResponse<>( result, null );
            return response;
        }


        List<GroupMessages> messages = messagingRepository.findMessagesByUserAndTrackGroup(group.getgCode(),user.getId(),member.getId());

        if(!messages.isEmpty()){
            List<MessageData> messageDataList = groupMsgList(messages, user);

            MessagesResponse dataResponse = new MessagesResponse(messageDataList);
            ApiResult result = new ApiResult(Constants.successErrNo,"successfully", true);
            response = new ApiResponse<>( result, dataResponse);
            return response;
        }
        else {
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"no Data", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

    }




    List<MessageData> groupMsgList(List<GroupMessages> groupMessages, User user){
        List<MessageData> msgList = new ArrayList<>();
        for (GroupMessages groupMembers : groupMessages) {
            MessageData dtl = new MessageData().convertMsgData(groupMembers, user);
            msgList.add(dtl);
        }
        return msgList;
    }



/////////////////////////////////////////////////////////////////////////


    public ApiResponse<Void> sendMessage(SendMessageRequest request) {
        ApiResponse<Void> response;
        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        if (request.getBody()==null||request.getBody().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field body is required", false), null );
            return response;
        }

        if (request.getToMember()==null||request.getToMember().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field ToMember is required", false), null );
            return response;
        }

        if (request.getgCode()==null||request.getgCode().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo, "field gCode is required", false), null );
            return response;
        }

        User user = userRepository.findById(Long.parseLong((request.getUserId()))).orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));

        TrackingGroup group = groupsRepository.findBygCode(request.getgCode());
        if (group==null){
            ApiResult result = new ApiResult(Constants.noGroupErrNo,"no group", false);
            response = new ApiResponse<>( result, null );
            return response;
        }


        GroupMembers FromMember = membersRepository.findByUser(user);

        GroupMembers toMember = membersRepository.findGroupMembersById(Long.parseLong(request.getToMember()));

        if (FromMember==null || toMember ==null){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"not found user as Member", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        if (FromMember.getTrackGroup()!=group || toMember.getTrackGroup()!=group ){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"user is not a Member of this group", false);
            response = new ApiResponse<>( result, null );
            return response;
        }



        GroupMessages msg = new GroupMessages();
        msg.setMsgStatus(0);
        msg.setMsgTitle(request.getTitle());
        msg.setMsgContent(request.getBody());
        msg.setMsgDate(new Date());
        msg.setFromMember(FromMember);
        msg.setToMember(toMember);
        msg.setTrackGroup(group);
        msg.setUser(user);

        messagingRepository.save(msg);

        ApiResult result = new ApiResult(Constants.successErrNo,"msg sent successfully", true);
        response = new ApiResponse<>( result, null);
        return response;
    }

    public ApiResponse<Void> updateMessage(SendMessageRequest request) {
        ApiResponse<Void> response;
        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        if (request.getStatus()==null||request.getStatus().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field body is required", false), null );
            return response;
        }


        User user = userRepository.findById(Long.parseLong((request.getUserId()))).orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));
        GroupMembers toMember = membersRepository.findByUser(user);

        if (toMember==null){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"not found user as Member", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        GroupMessages message = messagingRepository.findGroupMessagesById(Long.parseLong(request.getMsgID()));
        if (message==null){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"not found msg", false);
            response = new ApiResponse<>( result, null );
            return response;
        }


        if (message.getToMember()!=toMember || message.getToMember().getUser()!=user ){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"user is not the message writer", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        message.setMsgStatus(Integer.parseInt(request.getStatus()));
        message.setUpdateDate(new Date());
        messagingRepository.save(message);

        ApiResult result = new ApiResult(Constants.successErrNo,"msg updated successfully", true);
        response = new ApiResponse<>( result, null);
        return response;
    }


}

