package com.hash.hajjtracking.model;

import jakarta.persistence.*;
import java.util.Date;


@Entity
@Table(name = "messages")
public class GroupMessages {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "msg_title",  nullable = true)
    private String msgTitle;

    @Column(name = "msg_content")
    private String msgContent;

    @Column(name = "msg_date", nullable = false, columnDefinition="TIMESTAMP default CURRENT_TIMESTAMP")
    private Date msgDate;

    @Column(name = "update_date", columnDefinition="TIMESTAMP default null on update CURRENT_TIMESTAMP")
    private Date updateDate;


    @Column(name = "msg_status", nullable = false, length = 3, updatable = true)
    private Integer msgStatus = 0;

    @ManyToOne
    @JoinColumn(name = "from_member", referencedColumnName = "id",  nullable = true)
    private GroupMembers fromMember;

    @ManyToOne
    @JoinColumn(name = "to_member", referencedColumnName = "id",  nullable = true)
    private GroupMembers toMember;

    @ManyToOne
    @JoinColumn(name = "group_id", referencedColumnName = "g_code",  nullable = true)
    private TrackingGroup trackGroup;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id",  referencedColumnName = "id" ,  nullable = true)
    private User user;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMsgTitle() {
        return msgTitle;
    }

    public void setMsgTitle(String msgTitle) {
        this.msgTitle = msgTitle;
    }

    public String getMsgContent() {
        return msgContent;
    }

    public void setMsgContent(String msgContent) {
        this.msgContent = msgContent;
    }

    public Date getMsgDate() {
        return msgDate;
    }

    public void setMsgDate(Date msgDate) {
        this.msgDate = msgDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public Integer getMsgStatus() {
        return msgStatus;
    }

    public void setMsgStatus(Integer msgStatus) {
        this.msgStatus = msgStatus;
    }

    public GroupMembers getFromMember() {
        return fromMember;
    }

    public void setFromMember(GroupMembers fromMember) {
        this.fromMember = fromMember;
    }

    public GroupMembers getToMember() {
        return toMember;
    }

    public void setToMember(GroupMembers toMember) {
        this.toMember = toMember;
    }

    public TrackingGroup getTrackGroup() {
        return trackGroup;
    }

    public void setTrackGroup(TrackingGroup trackGroup) {
        this.trackGroup = trackGroup;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
