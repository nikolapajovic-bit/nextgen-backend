package com.nextgen.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "s_proizvodjac")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SProizvodjac {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProizovdjac")
    private Integer id;

    private String name;
}
