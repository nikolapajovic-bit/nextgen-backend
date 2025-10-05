package com.nextgen.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemModel {
    private Integer idGadgeta;
    private String modelGadgeta;
    private String imageUrl;
    private String proizvodjac;
    private Double cena;
    private Integer kolicina;
}
