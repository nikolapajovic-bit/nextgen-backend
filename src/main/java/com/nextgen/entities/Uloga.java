package com.nextgen.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "uloge")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Uloga {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idUloge")
    private Integer id;

    @Column(name = "uloga", nullable = false, unique = true)
    private String uloga;
}
