package com.nextgen.services;

import com.nextgen.mappers.STipMapper;
import com.nextgen.model.STipModel;
import com.nextgen.repositories.ISTipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class STipService {
    private final ISTipRepository sTipRepository;
    private final STipMapper sTipMapper;

    public List<STipModel> getAll() {
        return sTipRepository.findAll()
                .stream()
                .map(sTipMapper::toModel)
                .collect(Collectors.toList());
    }
}
