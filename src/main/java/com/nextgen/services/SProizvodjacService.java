package com.nextgen.services;

import com.nextgen.mappers.SProizvodjacMapper;
import com.nextgen.model.SProizvodjacModel;
import com.nextgen.repositories.ISProizvodjacRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SProizvodjacService {
    private final ISProizvodjacRepository sProizvodjacRepository;
    private final SProizvodjacMapper sProizvodjacMapper;

    public List<SProizvodjacModel> getAll() {
        return sProizvodjacRepository.findAll()
                .stream()
                .map(sProizvodjacMapper::toModel)
                .collect(Collectors.toList());
    }
}
