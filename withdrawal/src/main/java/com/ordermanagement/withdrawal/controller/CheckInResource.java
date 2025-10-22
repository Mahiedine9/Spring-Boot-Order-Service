package com.ordermanagement.withdrawal.controller;

import com.ordermanagement.withdrawal.application.CheckInService;
import com.ordermanagement.withdrawal.controller.dto.PickupTicketDto;
import com.ordermanagement.withdrawal.domain.model.PickupTicket;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("checkin")
public class CheckInResource {

    private final CheckInService checkInService;

    @PostMapping("{customerNo}")
    public ResponseEntity<PickupTicketDto> checkIn(@PathVariable Long customerNo) {
        PickupTicket ticket = checkInService.customerCheckIn(customerNo);

        return ResponseEntity.ok(PickupTicketDto.from(ticket));
    }
}