package com.nextgen.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "gadgets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Gadget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idGadget")
    private Integer id;

    private String model;
    private String opis;
    private Double cena;

    @ManyToOne
    @JoinColumn(name = "idProizvodjac")
    private SProizvodjac proizvodjac;

    @ManyToOne
    @JoinColumn(name = "idTip")
    private STip tip;

    private Integer kolicina;

    private String imageUrl;
}
