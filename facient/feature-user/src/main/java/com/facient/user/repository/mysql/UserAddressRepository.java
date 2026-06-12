package com.facient.user.repository.mysql;

import com.facient.user.model.entity.mysql.UserAddress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserAddressRepository
        extends JpaRepository<UserAddress, Long> {

    List<UserAddress> findByUserId(Long userId);
}