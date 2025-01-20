package com.hash.hajjtracking.repository;

import com.hash.hajjtracking.request.LoginRequest;
import com.hash.hajjtracking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
    User findUsersByMobileOrEmail(String mobile, String email);
    User findByMobile(String email);
    Optional<User> findById(Long id);

    User save(LoginRequest loginRequest);
}