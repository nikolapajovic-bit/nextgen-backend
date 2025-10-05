package com.nextgen.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemModel {
    private Integer id;
    private Integer idGadget;
    private String modelGadget;
    private Integer kolicina;
    private Double cena;
}
