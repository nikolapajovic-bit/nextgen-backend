package com.nextgen.mappers;

import com.nextgen.entities.Cart;
import com.nextgen.entities.CartItem;
import com.nextgen.model.CartItemModel;
import com.nextgen.model.CartModel;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CartMapper {
    public CartItemModel toModel(CartItem entity) {
        return CartItemModel.builder()
                .idGadgeta(entity.getGadget().getId())
                .modelGadgeta(entity.getGadget().getModel())
                .imageUrl(entity.getGadget().getImageUrl())
                .proizvodjac(entity.getGadget().getProizvodjac().getName())
                .cena(entity.getGadget().getCena())
                .kolicina(entity.getKolicina())
                .build();
    }

    public CartModel toModel(Cart entity) {
        return CartModel.builder()
                .id(entity.getId())
                .items(entity.getItems() != null
                    ? entity.getItems().stream().map(this::toModel).collect(Collectors.toList())
                    : java.util.Collections.emptyList())
                .build();
    }
}
