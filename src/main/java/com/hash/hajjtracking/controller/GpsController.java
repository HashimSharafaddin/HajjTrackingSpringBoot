package com.hash.hajjtracking.controller;

import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.request.AddGroupRequest;
import com.hash.hajjtracking.request.SaveGpsPointRequest;
import com.hash.hajjtracking.response.track.CurrentLocationsResponse;
import com.hash.hajjtracking.service.groups.GroupsService;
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
@RequestMapping("/track")
public class GpsController {

    @Autowired
    private final GpsService groupService;

    public GpsController(GpsService groupService) {
        this.groupService = groupService;
    }


    @PostMapping("/saveGpsPoint")
    public ResponseEntity<ApiResponse<CurrentLocationsResponse>> saveGpsPoint(@Valid @RequestBody RequestValue<SaveGpsPointRequest> requestValue) {
        ApiResponse<CurrentLocationsResponse> response;
        try {
            response = groupService.saveGpsPoint(requestValue.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }






}
