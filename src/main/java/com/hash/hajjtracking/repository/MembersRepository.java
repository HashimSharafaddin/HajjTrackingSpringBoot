package com.hash.hajjtracking.repository;

import com.hash.hajjtracking.model.GroupMembers;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface MembersRepository extends JpaRepository<GroupMembers, Long> {


     GroupMembers findByUser(User user);
     GroupMembers findGroupMembersByUser(User user);
     GroupMembers findGroupMembersById(long id);


     void deleteGroupMembersByTrackGroup(TrackingGroup group);

     @Modifying
     @Query(value = "DELETE FROM group_members WHERE id = ?1 ", nativeQuery = true)
     void deleteGroupMembersById(long member_id);



     @Query(value = "SELECT * FROM group_members WHERE user_id = ?1 ;", nativeQuery = true)
     GroupMembers getMembersByUserId(long userId);


     @Modifying
     @Query(value = "DELETE FROM gps_point WHERE member_id = ?1 ", nativeQuery = true)
     void deleteGpsPointByMemberId(long member_id);


     @Modifying
     @Query(value = "DELETE FROM messages WHERE from_member = ?1 OR to_member = ?1 ", nativeQuery = true)
     void deleteMessagesMemberId(long from_member_id, long to_member_id);


//     Optional<GroupMembers> findByUser(User user);


}
