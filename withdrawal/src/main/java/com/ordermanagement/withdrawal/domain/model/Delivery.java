package com.ordermanagement.withdrawal.domain.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;



@Entity
@Table(name = "delivery")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private ReadyOrder order;

    @ManyToOne
    @JoinColumn(name = "dock_id", nullable = false)
    private Dock dock;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private User employee;

    private LocalDateTime deliveredAt;



    public void assignEmployee(User employee) {
        this.employee = employee;
    }
    
    public void completeDelivery() {
        this.deliveredAt = LocalDateTime.now();
    }
    
    public boolean isCompleted() {
        return this.deliveredAt != null;
    }
    
    public boolean isAwaitingDelivery() {
        return this.deliveredAt == null;
    }
    
    
}

