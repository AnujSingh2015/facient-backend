package com.facient.user.repository.mysql;

import com.facient.user.model.entity.mysql.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;


public interface FacientUserRepository extends JpaRepository<UserDetails, Long> {

}
