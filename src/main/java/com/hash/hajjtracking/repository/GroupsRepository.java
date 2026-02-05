package com.hash.hajjtracking.repository;

import com.hash.hajjtracking.model.GpsPoint;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface GroupsRepository extends JpaRepository<TrackingGroup, Long> {


   TrackingGroup findBygCode(String gCode);

    @Modifying
    @Query(value = "DELETE FROM track_group WHERE g_code = ?1 ", nativeQuery = true)
    void deleteTrackingGroupByGCode(String gCode);

    @Modifying
    @Query(value = "DELETE FROM gathering_point WHERE group_id = ?1 ", nativeQuery = true)
    void deleteGatherPointByGCode(String gCode);


    @Modifying
    @Query(value = "DELETE FROM messages WHERE group_id = ?1 ", nativeQuery = true)
    void deleteGroupMessagesByGCode(String gCode);


    // Custom query to find by createdUser
    Optional<TrackingGroup> findByCreatedUser(User createdUser);

    // Alternatively, find by the user ID if you only have the user ID
    Optional<TrackingGroup> findByCreatedUserId(Long userId);

}
