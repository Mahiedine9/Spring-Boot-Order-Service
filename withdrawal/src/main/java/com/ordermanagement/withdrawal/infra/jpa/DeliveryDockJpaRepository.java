package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.infra.dao.DeliveryDockEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryDockJpaRepository extends JpaRepository<DeliveryDockEntity, Integer> {
}
