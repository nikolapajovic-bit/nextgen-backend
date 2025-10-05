package com.nextgen.mappers;

import com.nextgen.entities.STip;
import com.nextgen.model.STipModel;
import org.springframework.stereotype.Component;

@Component
public class STipMapper {
    public STipModel toModel(STip stip) {
        return STipModel.builder()
                .id(stip.getId())
                .name(stip.getName())
                .build();
    }

    public STip toEntity(STipModel model) {
        return STip.builder()
                .id(model.getId())
                .name(model.getName())
                .build();
    }
}
