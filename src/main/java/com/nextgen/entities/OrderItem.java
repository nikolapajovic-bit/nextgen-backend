package com.nextgen.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idOrderItem")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "idGadget")
    private Gadget gadget;

    @ManyToOne
    @JoinColumn(name = "idOrder")
    private Order order;

    private Integer kolicina;
    private Double cena;
}
