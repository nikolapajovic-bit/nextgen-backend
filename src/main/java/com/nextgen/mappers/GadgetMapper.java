package com.nextgen.mappers;

import com.nextgen.entities.Gadget;
import com.nextgen.entities.SProizvodjac;
import com.nextgen.entities.STip;
import com.nextgen.model.GadgetModel;
import org.springframework.stereotype.Component;

@Component
public class GadgetMapper {
    public GadgetModel toModel(Gadget gadget) {
        return GadgetModel.builder()
                .id(gadget.getId())
                .model(gadget.getModel())
                .opis(gadget.getOpis())
                .cena(gadget.getCena())
                .idProizvodjac(gadget.getProizvodjac().getId())
                .p_ime(gadget.getProizvodjac().getName())
                .idTip(gadget.getTip().getId())
                .kolicina(gadget.getKolicina())
                .imageUrl(gadget.getImageUrl())
                .build();
    }

    public Gadget toEntity(GadgetModel model, SProizvodjac proizvodjac, STip tip) {
        return Gadget.builder()
                .id(model.getId())
                .model(model.getModel())
                .opis(model.getOpis())
                .cena(model.getCena())
                .proizvodjac(proizvodjac)
                .tip(tip)
                .kolicina(model.getKolicina())
                .imageUrl(model.getImageUrl())
                .build();
    }
}
