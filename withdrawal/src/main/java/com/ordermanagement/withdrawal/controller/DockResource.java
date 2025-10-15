package com.ordermanagement.withdrawal.controller;

import com.ordermanagement.withdrawal.application.DockService;
import com.ordermanagement.withdrawal.controller.dto.DockDto;
import com.ordermanagement.withdrawal.domain.model.Dock;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/docks")
@RequiredArgsConstructor
public class DockResource {
    private final DockService service;

    // header X-User: login (admin1 / user1 pour démo)
    @GetMapping
    public Set<DockDto> list(@RequestHeader("X-User") String login){
        return service.list(login).stream().map(this::toDto).collect(Collectors.toSet());
    }

    @PostMapping
    public DockDto create(@RequestHeader("X-User") String login,
                          @RequestParam int number, @RequestParam int x, @RequestParam int y,
                          @RequestParam int length, @RequestParam int width){
        return toDto(service.create(login, number, x, y, length, width));
    }

    @PutMapping("/{number}")
    public DockDto update(@RequestHeader("X-User") String login, @PathVariable int number,
                          @RequestParam int x, @RequestParam int y,
                          @RequestParam int length, @RequestParam int width){
        return toDto(service.update(login, number, x, y, length, width));
    }

    @DeleteMapping("/{number}")
    public ResponseEntity<Void> delete(@RequestHeader("X-User") String login, @PathVariable int number){
        service.delete(login, number);
        return ResponseEntity.noContent().build();
    }

    private DockDto toDto(Dock d){
        return DockDto.builder()
                .number(d.getId().getValue())
                .x(d.getCoordinates().getX())
                .y(d.getCoordinates().getY())
                .length(d.getSize().getLength())
                .width(d.getSize().getWidth())
                .build();
    }
}