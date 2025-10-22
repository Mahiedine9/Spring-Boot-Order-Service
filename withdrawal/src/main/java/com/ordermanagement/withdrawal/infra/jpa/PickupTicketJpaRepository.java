package com.ordermanagement.withdrawal.infra.jpa;

import com.ordermanagement.withdrawal.infra.dao.PickupTicketDao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PickupTicketJpaRepository extends JpaRepository<PickupTicketDao, Long> {
    Optional<PickupTicketDao> findFirstByBarcode(String barcode);

    List<PickupTicketDao> findByOrderId(Long orderId);
}

