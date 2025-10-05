package com.nextgen.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    private String ime;
    private String prezime;
    private String username;
    private String email;
    private String password;
}
