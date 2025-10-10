package com.ordermanagement.withdrawal.adapters.out.persistence.mapper;

import com.ordermanagement.withdrawal.adapters.out.persistence.entity.DockEntity;
import com.ordermanagement.withdrawal.domain.model.Dock;
import org.springframework.stereotype.Component;

@Component
public class DockMapper {

    public Dock toDomain(DockEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return new Dock(
            entity.getId(),
            entity.getNumber(),
            entity.getX(),
            entity.getY(),
            entity.getLength(),
            entity.getWidth(),
            entity.getAvailable()
        );
    }

    public DockEntity toEntity(Dock domain) {
        if (domain == null) {
            return null;
        }
        
        return new DockEntity(
            domain.getId(),
            domain.getNumber(),
            domain.getX(),
            domain.getY(),
            domain.getLength(),
            domain.getWidth(),
            domain.getAvailable()
        );
    }

    
    public void updateEntity(Dock domain, DockEntity entity) {
        if (domain == null || entity == null) {
            return;
        }
        
        entity.setNumber(domain.getNumber());
        entity.setX(domain.getX());
        entity.setY(domain.getY());
        entity.setLength(domain.getLength());
        entity.setWidth(domain.getWidth());
        entity.setAvailable(domain.getAvailable());
    }
}