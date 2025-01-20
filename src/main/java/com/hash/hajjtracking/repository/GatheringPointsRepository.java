package com.hash.hajjtracking.repository;

import com.hash.hajjtracking.model.GatheringPoint;
import com.hash.hajjtracking.model.TrackingGroup;
import com.hash.hajjtracking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GatheringPointsRepository extends JpaRepository<GatheringPoint, Long> {

    GatheringPoint findByTrackGroup(TrackingGroup group);
    GatheringPoint findById(long id);

    void deleteGatheringPointByTrackGroup(TrackingGroup group);


}
