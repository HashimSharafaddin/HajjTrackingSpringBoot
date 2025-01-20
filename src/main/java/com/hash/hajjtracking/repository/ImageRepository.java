package com.hash.hajjtracking.repository;

import com.hash.hajjtracking.model.UserImages;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<UserImages, Long> {
}
