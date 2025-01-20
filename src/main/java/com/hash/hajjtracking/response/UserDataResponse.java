package com.hash.hajjtracking.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hash.hajjtracking.model.User;
import com.hash.hajjtracking.response.group.GroupData;
import com.hash.hajjtracking.util.ApiResult;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Date;




@JsonInclude(JsonInclude.Include.NON_NULL) // Excludes null fields from JSON
public class UserDataResponse {

    @JsonProperty("userData")
    private UserData userData;

    @JsonProperty("groupData")
    private GroupData groupData;

    public UserDataResponse(UserData userData, GroupData groupData) {
        this.userData = userData;
        this.groupData = groupData;
    }





    public static class UserData {

        private Long id;

        private String username;

        private String email;

        private String firstName;

        private String lastName;

        private String mobile;

        private String gender;

        private String age;

//        private String firebaseToken="";

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        private Date create_date;

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        private Date update_date ;


        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }


        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public String getAge() {
            return age;
        }

        public void setAge(String age) {
            this.age = age;
        }

//        public String getFirebaseToken() {
//            return firebaseToken;
//        }
//
//        public void setFirebaseToken(String firebaseToken) {
//            this.firebaseToken = firebaseToken;
//        }
//

        public Date getCreate_date() {
            return create_date;
        }

        public void setCreate_date(Date create_date) {
            this.create_date = create_date;
        }

        public Date getUpdate_date() {
            return update_date;
        }

        public void setUpdate_date(Date update_date) {
            this.update_date = update_date;
        }


       public UserData convertUserData(User user){

            UserData data = new UserData();
            data.setId(user.getId());
            data.setUsername(user.getUsername());
            data.setEmail(user.getEmail());
            data.setMobile(user.getMobile());
            data.setFirstName(user.getFirstName());
            data.setLastName(user.getLastName());
            data.setAge(String.valueOf(user.getAge()));
            data.setGender(String.valueOf(user.getGender()));
            data.setCreate_date(user.getCreate_date());
            data.setUpdate_date(user.getUpdate_date());
            return data;

        }
    }
}