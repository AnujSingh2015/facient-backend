package com.facient.user.repository.postgress;

import com.facient.user.model.entity.postgres.FacientOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacientOrderRepository extends JpaRepository<FacientOrder, Long> {

}