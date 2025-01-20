package com.hash.hajjtracking.model;

import jakarta.persistence.*;

import java.util.Date;


@Entity
@Table(name = "gps_point")
public class GpsPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long p_id;

    @Column(name = "lat_long",  nullable = false)
    private String latLong;

    @Column(name = "point_description")
    private String pointDescription;

    @Column(name = "gps_date", nullable = false, updatable = true, columnDefinition="TIMESTAMP default CURRENT_TIMESTAMP")
    private Date gpsDate;

    @Column(name = "battery_level", nullable = false, length = 3, updatable = true)
    private Integer batteryLevel = 50;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id",  referencedColumnName = "id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "group_id", referencedColumnName = "g_code",  nullable = true)
    private TrackingGroup trackGroup;

    @ManyToOne
    @JoinColumn(name = "member_id", referencedColumnName = "id",  nullable = true)
    private GroupMembers memberID;


    public Long getP_id() {
        return p_id;
    }

    public void setP_id(Long p_id) {
        this.p_id = p_id;
    }

    public String getLatLong() {
        if (latLong==null)
            return ",";
        return latLong;
    }

    public void setLatLong(String latLong) {
        this.latLong = latLong;
    }

    public String getPointDescription() {
        return pointDescription;
    }

    public void setPointDescription(String pointDescription) {
        this.pointDescription = pointDescription;
    }

    public Date getGpsDate() {
        return gpsDate;
    }

    public void setGpsDate(Date gpsDate) {
        this.gpsDate = gpsDate;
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

    public GroupMembers getMemberID() {
        return memberID;
    }

    public void setMemberID(GroupMembers memberID) {
        this.memberID = memberID;
    }

    public Integer getBatteryLevel() {
        if (batteryLevel==null)
            return 60;
        return batteryLevel;
    }

    public void setBatteryLevel(Integer batteryLevel) {
        this.batteryLevel = batteryLevel;
    }
}
