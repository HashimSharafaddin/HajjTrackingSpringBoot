package com.hash.hajjtracking.model;

import jakarta.persistence.*;

import java.util.Date;


@Entity
@Table(name = "gathering_point")
public class GatheringPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lat_long",  nullable = false)
    private String latLong;

    @Column(name = "p_name")
    private String pName;

    @Column(name = "p_description")
    private String pDescription;

    @Column(name = "gathering_date", nullable = false, updatable = false)
    private Date gatheringDate;

    @Column(name = "gathering_confirm_flag", nullable = false)
    private int gatheringConfirmFlag;

    @Column(name = "create_date", nullable = false, updatable = false, columnDefinition="TIMESTAMP default CURRENT_TIMESTAMP")
    private Date createDate;

    @Column(name = "update_date", columnDefinition="TIMESTAMP default null on update CURRENT_TIMESTAMP")
    private Date updateDate;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id",  referencedColumnName = "id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "group_id", referencedColumnName = "g_code",  nullable = true)
    private TrackingGroup trackGroup;





    public String getLatLong() {
        if (latLong==null)
            return ",";
        return latLong;
    }

    public void setLatLong(String latLong) {
        this.latLong = latLong;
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getpName() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

    public String getpDescription() {
        return pDescription;
    }

    public void setpDescription(String pDescription) {
        this.pDescription = pDescription;
    }

    public Date getGatheringDate() {
        return gatheringDate;
    }

    public void setGatheringDate(Date gatheringDate) {
        this.gatheringDate = gatheringDate;
    }

    public int getGatheringConfirmFlag() {
        return gatheringConfirmFlag;
    }

    public void setGatheringConfirmFlag(int gatheringConfirmFlag) {
        this.gatheringConfirmFlag = gatheringConfirmFlag;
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
}
