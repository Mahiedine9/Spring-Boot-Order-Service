package com.ordermanagement.preparation.infra.jpa;

import com.ordermanagement.preparation.infra.dao.OrderDao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaOrderRepository extends JpaRepository<OrderDao, Long> {
}
