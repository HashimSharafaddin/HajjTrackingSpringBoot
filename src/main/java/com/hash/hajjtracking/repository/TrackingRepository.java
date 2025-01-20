package com.hash.hajjtracking.repository;

import com.hash.hajjtracking.model.GpsPoint;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TrackingRepository  extends JpaRepository<GpsPoint, Long> {


//    @Query(value ="SELECT g FROM GpsPoint g WHERE g.user = :user AND g.trackGroup = :trackGroup LIMIT 1", nativeQuery = true)
//    GpsPoint findGpsPointByUserAndTrackGroup(@Param("user") User user, @Param("trackGroup") TrackingGroup trackGroup);

    @Query(value = "SELECT * FROM gps_point WHERE user_id = ?1 AND group_id = ?2 LIMIT 1", nativeQuery = true)
    GpsPoint findGpsPointByUserAndTrackGroup(Long userId, Long trackGroupId);

}
