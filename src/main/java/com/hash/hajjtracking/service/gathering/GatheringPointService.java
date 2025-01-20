package com.hash.hajjtracking.service.gathering;

import com.hash.hajjtracking.model.*;
import com.hash.hajjtracking.repository.*;
import com.hash.hajjtracking.request.AddGatheringPointRequest;
import com.hash.hajjtracking.util.ApiResponse;
import com.hash.hajjtracking.util.ApiResult;
import com.hash.hajjtracking.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;


@Service
public class GatheringPointService {

    private final GroupsRepository groupsRepository;
    private UserRepository userRepository;
    private GatheringPointsRepository gatheringPointsRepository;


    @Autowired
    public GatheringPointService(GroupsRepository repository,
                                 GatheringPointsRepository gatheringPointsRepository,
                                 UserRepository userRepository) {
        super();
        this.groupsRepository = repository;
        this.userRepository = userRepository;
        this.gatheringPointsRepository = gatheringPointsRepository;
     }




    public ApiResponse<Void> addNewPoint(AddGatheringPointRequest request) {
        ApiResponse<Void> response;
        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        if (request.getName()==null||request.getName().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field name is required", false), null );
            return response;
        }

        if (request.getLatLong()==null||request.getLatLong().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field LatLong is required", false), null );
            return response;
        }

        if (request.getGatherDate()==null||request.getGatherDate().toString().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field GatherDate is required", false), null );
            return response;
        }

        if (request.getgCode()==null||request.getgCode().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field gCode is required", false), null );
            return response;
        }


        User user = userRepository.findById(Long.parseLong((request.getUserId()))).orElseThrow(()
                -> new RuntimeException("User with ID " + request.getUserId() + " not found"));

        if (groupsRepository.findByCreatedUser(user).isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.noDataFoundErrNo,"User is not group creator", false), null );
            return response;
        }

        TrackingGroup group = groupsRepository.findBygCode(request.getgCode());
        if (group==null){
            ApiResult result = new ApiResult(Constants.noGroupErrNo,"no group", false);
            response = new ApiResponse<>( result, null );
            return response;
        }


        GatheringPoint existedPoint = gatheringPointsRepository.findByTrackGroup(group);
        if (existedPoint!=null && existedPoint.getGatheringConfirmFlag()==0){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "You already have an active point", false), null );
            return response;
        }

        GatheringPoint point = new GatheringPoint();
        point.setpName(request.getName());
        point.setpDescription(request.getDesc());
        point.setGatheringConfirmFlag(0);
        point.setLatLong(request.getLatLong());
        point.setGatheringDate(request.getGatherDate());
        point.setCreateDate(new Date());
        point.setTrackGroup(group);
        point.setUser(user);

        GatheringPoint savedPoint = gatheringPointsRepository.save(point);

        ApiResult result = new ApiResult(Constants.successErrNo,"Gather point Added successfully", true);
        response = new ApiResponse<>( result, null);
        return response;
    }



    public ApiResponse<Void> updateGatherPoint(AddGatheringPointRequest request) {
        ApiResponse<Void> response;

        if (request.getUserId()==null||request.getUserId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field userID is required", false), null );
            return response;
        }

        if (request.getGatheringPointId()==null||request.getGatheringPointId().isEmpty()){
            response = new ApiResponse<>(new ApiResult(Constants.fieldRequiredErrNo,
                    "field GatheringPointId is required", false), null );
            return response;
        }

        User user = userRepository.findById(Long.parseLong((request.getUserId())))
                .orElseThrow(() -> new RuntimeException("User with ID " + request.getUserId() + " not found"));


        if (groupsRepository.findByCreatedUser(user).isEmpty()){
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"User is not group creator", false);
            response = new ApiResponse<>( result, null );
            return response;
        }



        GatheringPoint existedPoint = gatheringPointsRepository.findById(Long.parseLong(request.getGatheringPointId()));

        if (existedPoint==null){
            response = new ApiResponse<>(new ApiResult(Constants.noDataFoundErrNo,
                    "Point is not exist", false), null );
            return response;
        }

        if (request.getLatLong()!=null && !request.getLatLong().isEmpty()){
            existedPoint.setLatLong(request.getLatLong());
        }

        if (request.getConfirmFlag()!=null && !request.getConfirmFlag().isEmpty()){
            existedPoint.setGatheringConfirmFlag(Integer.parseInt(request.getConfirmFlag()));
        }

//        if (request.getGatherDate()!=null && !request.getGatherDate().isEmpty()){
//
//        }


        GatheringPoint savedPoint = gatheringPointsRepository.save(existedPoint);


        ApiResult result = new ApiResult(Constants.successErrNo,"group Added successfuly", true);
        response = new ApiResponse<>( result, null);
        return response;
    }


}

