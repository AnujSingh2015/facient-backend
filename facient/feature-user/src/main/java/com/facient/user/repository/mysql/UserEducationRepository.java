package com.facient.user.repository.mysql;

import com.facient.user.model.entity.mysql.UserEducation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserEducationRepository
        extends JpaRepository<UserEducation, Long> {

    List<UserEducation> findByUserId(Long userId);
}
