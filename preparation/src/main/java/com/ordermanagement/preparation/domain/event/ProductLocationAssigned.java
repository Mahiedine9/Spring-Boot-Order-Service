package com.ordermanagement.preparation.domain.event;

import com.ordermanagement.preparation.domain.model.Location;
import com.ordermanagement.preparation.domain.model.ProductCode;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.Instant;

@Builder
@ToString
@Getter
@EqualsAndHashCode
public class ProductLocationAssigned implements ProductEvent {
    ProductCode productCode;
    Location location;
    Instant timestamp;

    @Override
    public <T> T accept(ProductEventVisitor<T> visitor) {
        return visitor.apply(this);
    }
}
