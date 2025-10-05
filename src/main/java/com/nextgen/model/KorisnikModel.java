package com.nextgen.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KorisnikModel {
    private Integer id;
    private String ime;
    private String prezime;
    private String username;
    private String email;
    private String uloga;
}
