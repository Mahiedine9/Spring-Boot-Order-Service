package com.ordermanagement.preparation.domain.port;

import com.ordermanagement.preparation.domain.model.Order;

import java.util.List;
import java.util.Optional;

public interface CommandRepository {

    List<Order> findCommandsToDeliverWithinNextMinutes(int minutes);

    Optional<Order> findById(String id);

    void save(Order order);
}


