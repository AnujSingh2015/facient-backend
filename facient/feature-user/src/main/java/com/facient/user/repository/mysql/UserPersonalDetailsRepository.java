package com.facient.user.repository.mysql;

import com.facient.user.model.entity.mysql.UserPersonalDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserPersonalDetailsRepository
        extends JpaRepository<UserPersonalDetails, Long> {

    Optional<UserPersonalDetails> findByUserId(Long userId);
}
