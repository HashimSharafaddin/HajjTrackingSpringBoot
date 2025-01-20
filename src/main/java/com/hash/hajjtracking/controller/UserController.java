package com.hash.hajjtracking.controller;
import com.hash.hajjtracking.request.RegistrationRequest;
import com.hash.hajjtracking.request.LoginRequest;
import com.hash.hajjtracking.model.User;
import com.hash.hajjtracking.response.UserDataResponse;
import com.hash.hajjtracking.service.user.ImageService;
import com.hash.hajjtracking.service.user.UserService;
import com.hash.hajjtracking.util.ApiResponse;
import com.hash.hajjtracking.util.ApiResult;
import com.hash.hajjtracking.util.RequestValue;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.hash.hajjtracking.util.Constants.uploadDir;


@Controller
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserDetailsService userDetailsService;


    @Autowired
    private final ImageService imageService;


    @Autowired
    private final UserService userService;

    public UserController(UserService userService, ImageService imageService) {
        this.userService = userService;
        this.imageService = imageService;
    }


    @PostMapping("/getUser")
    public ResponseEntity<ApiResponse<UserDataResponse>> getUser(@Valid @RequestBody RequestValue<RegistrationRequest> userDto) {
        ApiResponse<UserDataResponse> response;
        try {
            UserDataResponse.UserData user = userService.findByUsername(userDto.getValue().getUsername());
            UserDataResponse dataResponse = new UserDataResponse(user,null);
            ApiResult result = new ApiResult(0,"successful", true);
            response = new ApiResponse<>( result, dataResponse );
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }



    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDataResponse>> register(@Valid @RequestBody RequestValue<RegistrationRequest> userDto) {
        ApiResponse<UserDataResponse> response;
        try {
            response = userService.registerUser(userDto.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/checkLogin")
    public ResponseEntity<ApiResponse<UserDataResponse>> login(@Valid @RequestBody RequestValue<LoginRequest> request) {
        ApiResponse<UserDataResponse> response;
        try {
            response = userService.loginUser(request.getValue());
            return ResponseEntity.ok(response);
        }
        catch (RuntimeException e) {
            ApiResult result = new ApiResult(1,e.getMessage(), false);
            response = new ApiResponse<>( result, null);
            return ResponseEntity.ok(response);
        }
    }



    @PostMapping("/uploadImage")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String fileName = imageService.uploadImage(file);
            return ResponseEntity.ok("Image uploaded successfully: " + fileName);
        }
        catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to upload image: " + e.getMessage());
        }
    }



    @GetMapping("/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {

        try {
            Path filePath = Paths.get(uploadDir).resolve(filename).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }


}
