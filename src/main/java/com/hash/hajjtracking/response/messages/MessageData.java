package com.hash.hajjtracking.response.messages;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hash.hajjtracking.model.GroupMessages;
import com.hash.hajjtracking.model.User;
import com.hash.hajjtracking.util.QRCodeUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;


public class MessageData {

     private String msgID;
     private String gCode;
     private String fromUserId;
     private String toUserId;
     private String title;
     private String body;
     private String fromMemberID;
     private String fromMemberName;
     private String toMemberId;
     private String toMemberName;
     private String msgType;
     private String status;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date msgDate;
    boolean isNew;


    public String getMsgID() {
         return msgID;
     }

     public void setMsgID(String msgID) {
         this.msgID = msgID;
     }

     public String getgCode() {
         return gCode;
     }

     public void setgCode(String gCode) {
         this.gCode = gCode;
     }

     public String getTitle() {
         return title;
     }

     public void setTitle(String title) {
         this.title = title;
     }

     public String getMsgType() {
         return msgType;
     }

     public void setMsgType(String msgType) {
         this.msgType = msgType;
     }

     public String getFromUserId() {
         return fromUserId;
     }

     public void setFromUserId(String fromUserId) {
         this.fromUserId = fromUserId;
     }

     public boolean isNew() {
         return isNew;
     }

     public void setNew(boolean aNew) {
         isNew = aNew;
     }

     public String getStatus() {
         return status;
     }

     public void setStatus(String status) {
         this.status = status;
     }

     public String getToUserId() {
         return toUserId;
     }

     public void setToUserId(String toUserId) {
         this.toUserId = toUserId;
     }

     public String getBody() {
         return body;
     }

     public void setBody(String body) {
         this.body = body;
     }

     public void setMsgDate(Date msgDate) {
         this.msgDate = msgDate;
     }

    public void setFromMemberID(String fromMemberID) {
        this.fromMemberID = fromMemberID;
    }

    public String getFromMemberID() {
        return fromMemberID;
    }

    public Date getMsgDate() {
        return msgDate;
    }

    public void setFromMemberName(String fromMemberName) {
        this.fromMemberName = fromMemberName;
    }

    public String getFromMemberName() {
        return fromMemberName;
    }

    public String getToMemberId() {
        return toMemberId;
    }

    public void setToMemberId(String toMemberId) {
        this.toMemberId = toMemberId;
    }

    public String getToMemberName() {
        return toMemberName;
    }

    public void setToMemberName(String toMemberName) {
        this.toMemberName = toMemberName;
    }




    public MessageData convertMsgData(GroupMessages dbMessage, User user){
        MessageData data = new MessageData();
        data.setMsgID(String.valueOf(dbMessage.getId()));
        data.setTitle(dbMessage.getMsgTitle());
        data.setBody(String.valueOf(dbMessage.getMsgContent()));
        data.setgCode(dbMessage.getTrackGroup().getgCode());
        data.setNew(dbMessage.getMsgStatus()==0);
        data.setStatus(String.valueOf(dbMessage.getMsgStatus()));
        data.setMsgDate(dbMessage.getMsgDate());

        data.setFromUserId(String.valueOf(dbMessage.getUser().getId()));
        data.setFromMemberID(String.valueOf(dbMessage.getFromMember().getId()));
        data.setFromMemberName(dbMessage.getFromMember().getUser().getFirstName());

        data.setToUserId(String.valueOf(dbMessage.getToMember().getUser().getId()));
        data.setToMemberId(String.valueOf(dbMessage.getToMember().getId()));
        data.setToMemberName(dbMessage.getToMember().getUser().getFirstName());


         if (dbMessage.getUser()==user){
             data.setMsgType("sent");
         }
         else {
             data.setMsgType("inbox");
         }

        return data;
        }

 }
