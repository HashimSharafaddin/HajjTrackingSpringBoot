package com.hash.hajjtracking.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Entity
@Table(name = "group_members")
public class GroupMembers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "is_creator", nullable = false)
    boolean isCreator;

    @Column(name = "join_date", nullable = false, updatable = false, columnDefinition="TIMESTAMP default CURRENT_TIMESTAMP")
    private Date joinDate;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id",  referencedColumnName = "id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "group_id", referencedColumnName = "g_code", nullable = true)
    private TrackingGroup trackGroup;


    @OneToMany(mappedBy = "memberID", cascade = CascadeType.ALL, orphanRemoval = true)
    List<GpsPoint> gpsPointList = new ArrayList<>();


    @OneToMany(mappedBy = "fromMember",  cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GroupMessages> sentMessages = new ArrayList<>() ;

    @OneToMany(mappedBy = "toMember",  cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GroupMessages> receivedMessages = new ArrayList<>() ;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isCreator() {
        return isCreator;
    }

    public void setCreator(boolean creator) {
        isCreator = creator;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public TrackingGroup getTrackGroup() {
        return trackGroup;
    }

    public void setTrackGroup(TrackingGroup trackGroup) {
        this.trackGroup = trackGroup;
    }


    public List<GpsPoint> getGpsPointList() {
        return gpsPointList;
    }

    public void setGpsPointList(List<GpsPoint> gpsPointList) {
        this.gpsPointList = gpsPointList;
    }


    public List<GroupMessages> getSentMessages() {
        return sentMessages;
    }

    public void setSentMessages(List<GroupMessages> sentMessages) {
        this.sentMessages = sentMessages;
    }

    public List<GroupMessages> getReceivedMessages() {
        return receivedMessages;
    }

    public void setReceivedMessages(List<GroupMessages> receivedMessages) {
        this.receivedMessages = receivedMessages;
    }

    public void addGpsPoint(GpsPoint gpsPoint) {
        gpsPoint.setMemberID(this);
        gpsPointList.add(gpsPoint);
    }
}
