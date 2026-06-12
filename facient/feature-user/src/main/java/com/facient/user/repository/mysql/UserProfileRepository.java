package com.facient.user.repository.mysql;


import com.facient.user.model.entity.mysql.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserProfileRepository extends JpaRepository<UserDetails, Long> {

    Optional<UserDetails> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByPassword(String password);

}
