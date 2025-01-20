package com.hash.hajjtracking.service.user;


import com.hash.hajjtracking.model.GroupMembers;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.repository.MembersRepository;
import com.hash.hajjtracking.request.RegistrationRequest;
import com.hash.hajjtracking.request.LoginRequest;
import com.hash.hajjtracking.model.User;
import com.hash.hajjtracking.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
import com.hash.hajjtracking.response.UserDataResponse;
import com.hash.hajjtracking.response.group.GroupData;
import com.hash.hajjtracking.util.ApiResponse;
import com.hash.hajjtracking.util.ApiResult;
import com.hash.hajjtracking.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.hash.hajjtracking.response.UserDataResponse.UserData ;

import java.util.Date;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    PasswordEncoder passwordEncoder;

    private UserRepository userRepository;
    private MembersRepository membersRepository;


    @Autowired
    public UserServiceImpl(UserRepository userRepository, MembersRepository membersRepository) {
        super();
        this.userRepository = userRepository;
        this.membersRepository = membersRepository;
    }

    @Override
    public UserData findByUsername(String username) {
        UserData userData = new UserData();
        User user =  userRepository.findByUsername(username);
        if (user == null ) {
            throw new RuntimeException("No user");
        }
        return userData.convertUserData(user);
    }


    @Override
    public User save(LoginRequest loginRequest) {

        if (userRepository.findByUsername(loginRequest.getUsername()) != null ||
            userRepository.findByMobile(loginRequest.getMobile()) != null) {
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setUsername(loginRequest.getUsername());
        user.setPassword(passwordEncoder.encode(loginRequest.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public ApiResponse<UserDataResponse> registerUser(RegistrationRequest userDto) {
        ApiResponse<UserDataResponse> response;


        if (userDto.getMobile()==null){
            ApiResult result = new ApiResult(Constants.fieldRequiredErrNo,"enter Mobile", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        if (userDto.getEmail()==null){
            ApiResult result = new ApiResult(Constants.fieldRequiredErrNo,"enter Email", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        if (userDto.getPassword()==null){
            ApiResult result = new ApiResult(Constants.fieldRequiredErrNo,"enter Password", false);
            response = new ApiResponse<>( result, null );
            return response;
        }

        if (userRepository.findByUsername(userDto.getUsername()) != null ||
            userRepository.findByMobile(userDto.getMobile()) != null) {
            ApiResult result = new ApiResult(Constants.noDataFoundErrNo,"User with these email or mobile is already exists", false);
            response = new ApiResponse<>( result, null );
            return response;
        }


        User user = new User();
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setFirstName(userDto.getU_first_name());
        user.setLastName(userDto.getU_last_name());
        user.setEmail(userDto.getEmail());
        user.setMobile(userDto.getMobile());
        user.setUsername(userDto.getEmail());
        user.setGender(Integer.parseInt(userDto.getU_gender()));
        user.setAge(Integer.parseInt(userDto.getU_age()));
        user.setCreate_date(new Date());
        user.setFirebaseToken(userDto.getFirebaseToken());

        User savedUser = userRepository.save(user);

        UserDataResponse.UserData userData = new UserData().convertUserData(savedUser);
        UserDataResponse dataResponse = new UserDataResponse(userData, null);
        response = new ApiResponse<>(new  ApiResult(0,"successful", true), dataResponse );
        return response;
    }



    @Override
    public ApiResponse<UserDataResponse> loginUser(LoginRequest request) {
        ApiResponse<UserDataResponse> response;
        User user = userRepository.findUsersByMobileOrEmail(request.getUsername(),request.getUsername());
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("بيانات غير صحيحة");
        }
        UserDataResponse dataResponse;


        UserDataResponse.UserData userData = new UserData().convertUserData(user);

        System.out.println("user id: " + user.getId());

        GroupMembers member = membersRepository.getMembersByUserId(user.getId());
        System.out.println("Member: " + member);

        if (member!=null){
            GroupData gData = new GroupData().convertGroupData(member.getTrackGroup());
            dataResponse  = new UserDataResponse(userData, gData);
        }
            else {
            dataResponse  = new UserDataResponse(userData, null);
        }

//        UserDataResponse dataResponse = new UserDataResponse(userData, gData);
        response = new ApiResponse<>(new  ApiResult(0,"successful", true), dataResponse );
        return response;

    }




}