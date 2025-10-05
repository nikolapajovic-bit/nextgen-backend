package com.nextgen.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "s_tip")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class STip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idTip")
    private Integer id;

    private String name;
}
