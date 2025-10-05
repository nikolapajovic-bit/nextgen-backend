package com.nextgen.services;

import com.nextgen.entities.*;
import com.nextgen.enumeration.PaymentMethod;
import com.nextgen.mappers.OrderMapper;
import com.nextgen.model.CheckoutRequest;
import com.nextgen.model.OrderModel;
import com.nextgen.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final IOrderRepository orderRepository;
    private final IOrderItemRepository orderItemRepository;
    private final IKorisnikRepository korisnikRepository;
    private final IGadgetRepository gadgetRepository;
    private final ICartRepository cartRepository;
    private final OrderMapper orderMapper;

    public List<OrderModel> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toModel)
                .collect(Collectors.toList());
    }

    public List<OrderModel> getOrdersByKorisnikId(Integer idKorisnik) {
        return orderRepository.findByKorisnik_Id(idKorisnik).stream()
                .map(orderMapper::toModel)
                .collect(Collectors.toList());
    }

    public void createOrderFromCart(Integer idKorisnik, CheckoutRequest request) {
        Korisnik korisnik = korisnikRepository.findById(idKorisnik)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen"));

        Cart cart = cartRepository.findByKorisnikId(idKorisnik)
                .orElseThrow(() -> new RuntimeException("Korpa nije pronađena"));

        List<CartItem> cartItems = cart.getItems();
        if (cartItems == null || cartItems.isEmpty()) {
            throw new RuntimeException("Korpa je prazna");
        }

        Order order = Order.builder()
                .createdAt(LocalDateTime.now())
                .korisnik(korisnik)
                .shippingAddress(request.getShippingAddress())
                .paymentMethod(request.getPaymentMethod())
                .build();

        order = orderRepository.save(order);

        for (CartItem cartItem : cartItems) {
            Gadget gadget = cartItem.getGadget();

            if (cartItem.getKolicina() < 1 || cartItem.getKolicina() > gadget.getKolicina()) {
                throw new RuntimeException("Količina nije validna za gadget: " + gadget.getModel());
            }

            gadget.setKolicina(gadget.getKolicina() - cartItem.getKolicina());
            gadgetRepository.save(gadget);

            OrderItem item = orderMapper.toEntity(
                    order,
                    gadget,
                    cartItem.getKolicina(),
                    cartItem.getKolicina() * gadget.getCena()
            );
            orderItemRepository.save(item);
        }

        cart.getItems().clear();
        cartRepository.save(cart);
    }
}
