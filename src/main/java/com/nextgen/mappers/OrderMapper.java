package com.nextgen.mappers;

import com.nextgen.entities.Gadget;
import com.nextgen.entities.Order;
import com.nextgen.entities.OrderItem;
import com.nextgen.model.OrderItemModel;
import com.nextgen.model.OrderModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {
    public OrderModel toModel(Order order) {
        return OrderModel.builder()
                .id(order.getId())
                .createdAt(order.getCreatedAt())
                .idKorisnik(order.getKorisnik().getId())
                .korisnikIme(order.getKorisnik().getIme())
                .korisnikPrezime(order.getKorisnik().getPrezime())
                .korisnikUsername(order.getKorisnik().getUsername())
                .items(order.getItems()
                        .stream()
                        .map(this::toItemModel)
                        .collect(Collectors.toList()))
                .shippingAddress(order.getShippingAddress())
                .paymentMethod(order.getPaymentMethod())
                .build();
    }

    public OrderItemModel toItemModel(OrderItem item) {
        return OrderItemModel.builder()
                .id(item.getId())
                .idGadget(item.getGadget().getId())
                .modelGadget(item.getGadget().getModel())
                .kolicina(item.getKolicina())
                .cena(item.getCena())
                .build();
    }

    public OrderItem toEntity(Order order, Gadget gadget, Integer kolicina, Double cena) {
        return OrderItem.builder()
                .order(order)
                .gadget(gadget)
                .kolicina(kolicina)
                .cena(cena)
                .build();
    }
}
