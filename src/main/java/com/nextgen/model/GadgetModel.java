package com.nextgen.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GadgetModel {
    private Integer id;
    private String model;
    private String opis;
    private Double cena;
    private Integer idProizvodjac;
    private Integer idTip;
    private Integer kolicina;
    private String imageUrl;

    private String p_ime;
}
