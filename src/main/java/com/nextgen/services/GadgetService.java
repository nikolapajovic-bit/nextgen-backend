package com.nextgen.services;

import com.nextgen.entities.Gadget;
import com.nextgen.entities.SProizvodjac;
import com.nextgen.entities.STip;
import com.nextgen.mappers.GadgetMapper;
import com.nextgen.model.GadgetModel;
import com.nextgen.model.SProizvodjacModel;
import com.nextgen.model.STipModel;
import com.nextgen.repositories.IGadgetRepository;
import com.nextgen.repositories.ISProizvodjacRepository;
import com.nextgen.repositories.ISTipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GadgetService {
    private final IGadgetRepository gadgetRepository;
    private final ISProizvodjacRepository sProizvodjacRepository;
    private final ISTipRepository sTipRepository;
    private final GadgetMapper gadgetMapper;

    public List<GadgetModel> getAllGadgets() {
        return gadgetRepository.findAll()
                .stream()
                .map(gadgetMapper::toModel)
                .collect(Collectors.toList());
    }

    public GadgetModel getGadgetById(Integer id) {
        Gadget gadget = gadgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gadget nije pronadjen"));

        return gadgetMapper.toModel(gadget);
    }

    public GadgetModel createGadget(GadgetModel model) {
        SProizvodjac proizvodjac = sProizvodjacRepository.findById(model.getIdProizvodjac())
                .orElseThrow(() -> new RuntimeException("Proizvodjac nije pronadjen"));
        STip tip = sTipRepository.findById(model.getIdTip())
                .orElseThrow(() -> new RuntimeException("Tip nije pronadjen"));

        Gadget gadget = gadgetMapper.toEntity(model, proizvodjac, tip);
        gadget = gadgetRepository.save(gadget);
        return gadgetMapper.toModel(gadget);
    }

    public GadgetModel updateGadget(Integer id, GadgetModel model) {
        Gadget existing = gadgetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gadget nije pronadjen"));
        SProizvodjac proizvodjac = sProizvodjacRepository.findById(model.getIdProizvodjac())
                .orElseThrow(() -> new RuntimeException("Proizvodjac nije pronadjen"));
        STip tip = sTipRepository.findById(model.getIdTip())
                .orElseThrow(() -> new RuntimeException("Tip nije pronadjen"));

        existing.setModel(model.getModel());
        existing.setOpis(model.getOpis());
        existing.setCena(model.getCena());
        existing.setProizvodjac(proizvodjac);
        existing.setTip(tip);
        existing.setKolicina(model.getKolicina());

        gadgetRepository.save(existing);
        return gadgetMapper.toModel(existing);
    }

    public void deleteGadget(Integer id) {
        gadgetRepository.deleteById(id);
    }
}
