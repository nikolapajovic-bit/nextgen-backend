package com.nextgen.mappers;

import com.nextgen.entities.Korisnik;
import com.nextgen.model.KorisnikModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class KorisnikMapper {

    public KorisnikModel toModel(Korisnik entity) {
        return KorisnikModel.builder()
                .id(entity.getId())
                .ime(entity.getIme())
                .prezime(entity.getPrezime())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .uloga(entity.getUloga().getUloga())
                .build();
    }

    public List<KorisnikModel> toModelList(List<Korisnik> entities) {
        return entities.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }
}
