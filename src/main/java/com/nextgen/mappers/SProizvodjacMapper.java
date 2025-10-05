package com.nextgen.mappers;

import com.nextgen.entities.SProizvodjac;
import com.nextgen.model.SProizvodjacModel;
import org.springframework.stereotype.Component;

@Component
public class SProizvodjacMapper {
    public SProizvodjacModel toModel(SProizvodjac sproizvodjac) {
        return SProizvodjacModel.builder()
                .id(sproizvodjac.getId())
                .name(sproizvodjac.getName())
                .build();
    }

    public SProizvodjac toEntity(SProizvodjacModel model) {
        return SProizvodjac.builder()
                .id(model.getId())
                .name(model.getName())
                .build();
    }
}
