package com.hash.hajjtracking.controller;
import com.hash.hajjtracking.request.AddGatheringPointRequest;
import com.hash.hajjtracking.request.AddGroupRequest;
import com.hash.hajjtracking.response.group.GroupDataResponse;
import com.hash.hajjtracking.service.gathering.GatheringPointService;
import com.hash.hajjtracking.service.groups.GroupsService;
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
@RequestMapping("/group")
public class GroupsController {

//    @Autowired
    private final GroupsService groupService;

    @Autowired
    private final GatheringPointService gatheringService;

    public GroupsController(GroupsService groupService, GatheringPointService gatheringService) {
        this.groupService = groupService;
        this.gatheringService = gatheringService;
    }


    @PostMapping("/addNewGroup")
    public ResponseEntity<ApiResponse<GroupDataResponse>> addNewGroup(@Valid @RequestBody RequestValue<AddGroupRequest> requestValue) {
        ApiResponse<GroupDataResponse> response;

        try {
            response = groupService.addNewGroup(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/getGroupInfo")
    public ResponseEntity<ApiResponse<GroupDataResponse>> getGroupInfo(@Valid @RequestBody RequestValue<AddGroupRequest> requestValue) {
        ApiResponse<GroupDataResponse> response;

        try {
            response = groupService.getGroupInfo(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }



    @PostMapping("/updateTrackingGroup")
    public ResponseEntity<ApiResponse<GroupDataResponse>> updateTrackingGroup(@Valid @RequestBody RequestValue<AddGroupRequest> requestValue) {
        ApiResponse<GroupDataResponse> response;

        try {
            response = groupService.updateTrackingGroup(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }



    @PostMapping("/joinGroup")
    public ResponseEntity<ApiResponse<GroupDataResponse>> joinGroup(@Valid @RequestBody RequestValue<AddGroupRequest> requestValue) {
        ApiResponse<GroupDataResponse> response;
        try {
          response = groupService.joinGroup(requestValue.getValue());
          return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/deleteGroup")
    public ResponseEntity<ApiResponse<GroupDataResponse>> deleteGroup(@Valid @RequestBody RequestValue<AddGroupRequest> requestValue) {
        ApiResponse<GroupDataResponse> response;
        try {
          response = groupService.deleteGroup(requestValue.getValue());
          return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

   @PostMapping("/exitGroup")
    public ResponseEntity<ApiResponse<GroupDataResponse>> exitGroup(@Valid @RequestBody RequestValue<AddGroupRequest> requestValue) {
        ApiResponse<GroupDataResponse> response;
        try {
          response = groupService.exitGroup(requestValue.getValue());
          return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/addNewGatherPoint")
    public ResponseEntity<ApiResponse<Void>> addNewGatherPoint(@Valid @RequestBody RequestValue<AddGatheringPointRequest> requestValue) {
        ApiResponse<Void> response;
        try {
            response = gatheringService.addNewPoint(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/updateGatherPoint")
    public ResponseEntity<ApiResponse<Void>> updateGatherPoint(@Valid @RequestBody RequestValue<AddGatheringPointRequest> requestValue) {
        ApiResponse<Void> response;
        try {
            response = gatheringService.updateGatherPoint(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }



}
