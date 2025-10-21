package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.infra.dao.OrderDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderJpaRepository extends JpaRepository<OrderDao, Long> {

    Optional<OrderDao> findFirstByCustomerUserIdAndStatus(Long customerUserId, String status);
}
