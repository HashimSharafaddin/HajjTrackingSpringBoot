package com.hash.hajjtracking.service.user;

import com.hash.hajjtracking.request.RegistrationRequest;
import com.hash.hajjtracking.request.LoginRequest;
import com.hash.hajjtracking.model.User;
import com.hash.hajjtracking.response.UserDataResponse;
import com.hash.hajjtracking.util.ApiResponse;

public interface UserService {

    UserDataResponse.UserData findByUsername(String username);

    User save(LoginRequest loginRequest);

    ApiResponse<UserDataResponse> loginUser(LoginRequest request) ;


    ApiResponse<UserDataResponse>  registerUser(RegistrationRequest  request);


}
