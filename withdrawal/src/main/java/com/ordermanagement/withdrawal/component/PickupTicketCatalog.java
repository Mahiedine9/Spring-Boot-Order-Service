package com.ordermanagement.withdrawal.component;

import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Collections;
import java.util.Set;

@Getter
@Setter
@EqualsAndHashCode
@RequiredArgsConstructor(staticName = "with")
public class PickupTicketCatalog {

    private final Set<PickupTicket> pickupTickets;

    public static final PickupTicketCatalog EMPTY = PickupTicketCatalog.with(Collections.emptySet());
}