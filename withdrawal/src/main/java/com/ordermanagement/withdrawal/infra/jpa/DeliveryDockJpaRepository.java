package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.infra.dao.DeliveryDockDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeliveryDockJpaRepository extends JpaRepository<DeliveryDockDao, Integer> {
    Optional<DeliveryDockDao> findFirstByAvailableTrue();
}
