package com.hash.hajjtracking.controller;

import com.hash.hajjtracking.request.AddGroupRequest;
import com.hash.hajjtracking.request.SaveGpsPointRequest;
import com.hash.hajjtracking.request.SendMessageRequest;
import com.hash.hajjtracking.response.group.GroupDataResponse;
import com.hash.hajjtracking.response.messages.MessagesResponse;
import com.hash.hajjtracking.response.track.CurrentLocationsResponse;
import com.hash.hajjtracking.service.gathering.GatheringPointService;
import com.hash.hajjtracking.service.groups.GroupsService;
import com.hash.hajjtracking.service.messaging.MessagingService;
import com.hash.hajjtracking.service.track.GpsService;
import com.hash.hajjtracking.util.ApiResponse;
import com.hash.hajjtracking.util.ApiResult;
import com.hash.hajjtracking.util.RequestValue;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/messaging")
public class MessagingController {


    private final MessagingService messagingService;

    public MessagingController(MessagingService messagingService) {
        this.messagingService = messagingService;
    }

    @PostMapping("/sendMessage")
    public ResponseEntity<ApiResponse<Void>> sendMessage(@Valid @RequestBody RequestValue<SendMessageRequest> requestValue) {
        ApiResponse<Void> response;

        try {
            response = messagingService.sendMessage(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/getMessages")
    public ResponseEntity<ApiResponse<MessagesResponse>> getGroupInfo(@Valid @RequestBody RequestValue<SendMessageRequest> requestValue) {
        ApiResponse<MessagesResponse> response;
        try {
            response = messagingService.getUserMessages(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }


    @PostMapping("/updateMessageStatus")
    public ResponseEntity<ApiResponse<Void>> updateTrackingGroup(@Valid @RequestBody RequestValue<SendMessageRequest> requestValue) {
        ApiResponse<Void> response;
        try {
            response = messagingService.updateMessage(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

}
