package com.hash.hajjtracking.model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Entity
@Table(name = "track_group")
public class TrackingGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long g_id;

    @Column(name = "g_code", unique = true, nullable = false)
    private String gCode;

    @Column(name = "g_name",  nullable = false)
    private String gName;

    @Column(name = "g_desc")
    private String gDesc;

    @Column(name = "circle_area", length = 11, nullable = false)
    private int circleArea;

    @Column(name = "is_active")
    boolean isActive;

    @Column(name = "create_date", nullable = false, updatable = false, columnDefinition="TIMESTAMP default CURRENT_TIMESTAMP")
    private Date createDate;

    @Column(name = "update_date", columnDefinition="TIMESTAMP default null on update CURRENT_TIMESTAMP")
    private Date updateDate;

    @Column(name = "g_type")
    private String gType;

    @Column(name = "g_curr_step")
    private String gCurrentStep;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "created_user_id", referencedColumnName = "id")
    private User createdUser;

    @OneToMany(mappedBy = "trackGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    List<GroupMembers> groupMembersList = new ArrayList<>();


    @OneToMany(mappedBy = "trackGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    List<GroupMessages> groupMessagesList = new ArrayList<>();


    public Long getG_id() {
        return g_id;
    }

    public void setG_id(Long g_id) {
        this.g_id = g_id;
    }

    public String getgCode() {
        return gCode;
    }

    public void setgCode(String gCode) {
        this.gCode = gCode;
    }

    public String getgName() {
        return gName;
    }

    public void setgName(String gName) {
        this.gName = gName;
    }

    public String getgDesc() {
        return gDesc;
    }

    public void setgDesc(String gDesc) {
        this.gDesc = gDesc;
    }

    public int getCircleArea() {
        return circleArea;
    }

    public void setCircleArea(int circleArea) {
        this.circleArea = circleArea;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public User getCreatedUser() {
        return createdUser;
    }

    public void setCreatedUser(User createdUser) {
        this.createdUser = createdUser;
    }

    public List<GroupMembers> getGroupMembersList() {
        return groupMembersList;
    }

    public void setGroupMembersList(List<GroupMembers> groupMembersList) {
        this.groupMembersList = groupMembersList;
    }


    public String getgType() {
        if (gType==null)
            return "1";
        return gType;
    }

    public void setgType(String gType) {
        this.gType = gType;
    }

    public String getgCurrentStep() {
        if (gCurrentStep==null)
            return "1";
        return gCurrentStep;
    }

    public void setgCurrentStep(String gCurrentStep) {
        this.gCurrentStep = gCurrentStep;
    }
}
