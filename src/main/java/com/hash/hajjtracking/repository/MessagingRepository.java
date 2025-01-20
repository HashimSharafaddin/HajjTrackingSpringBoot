package com.hash.hajjtracking.repository;

import com.hash.hajjtracking.model.GpsPoint;
import com.hash.hajjtracking.model.GroupMessages;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MessagingRepository extends JpaRepository<GroupMessages, Long> {



    @Query(value = "SELECT * FROM messages WHERE  group_id = ?1 AND (user_id = ?2 OR to_member = ?3) ", nativeQuery = true)
    List<GroupMessages> findMessagesByUserAndTrackGroup(String trackGroupId, Long userId, Long memberId );


    GroupMessages findGroupMessagesById(long id);
}
