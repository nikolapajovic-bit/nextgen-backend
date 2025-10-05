package com.nextgen.services;

import com.nextgen.entities.*;
import com.nextgen.mappers.CartMapper;
import com.nextgen.model.CartItemModel;
import com.nextgen.model.CartModel;
import com.nextgen.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final ICartRepository cartRepository;
    private final ICartItemRepository cartItemRepository;
    private final IKorisnikRepository korisnikRepository;
    private final IGadgetRepository gadgetRepository;
    private final CartMapper cartMapper;

    public CartModel getCartForUser(String username) {
        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));

        Cart cart = cartRepository.findByKorisnik(korisnik)
                .orElseGet(() -> {
                    Cart newCart = Cart.builder()
                            .korisnik(korisnik)
                            .build();

                    return cartRepository.save(newCart);
                });

        return cartMapper.toModel(cart);
    }

    public CartModel addToCart(String username, Integer idGadget, Integer kolicina) {
        if(kolicina < 1) {
            throw new IllegalArgumentException("Minimalna kolicina mora biti 1!");
        }

        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));
        Gadget gadget = gadgetRepository.findById(idGadget)
                .orElseThrow(() -> new RuntimeException("Gadget nije pronadjen"));

        if(kolicina > gadget.getKolicina()) {
            throw new IllegalArgumentException("Trazena kolicina prelazi dostupnu kolicinu!");
        }

        Cart cart = cartRepository.findByKorisnik(korisnik)
                .orElseGet(() -> Cart.builder().korisnik(korisnik).build());

        CartItem item = cartItemRepository.findByCartAndGadgetId(cart.getId(), idGadget)
                .orElse(CartItem.builder()
                        .cart(cart)
                        .gadget(gadget)
                        .kolicina(0)
                        .build());

        int novaKolicina = item.getKolicina() + kolicina;
        if(novaKolicina > gadget.getKolicina()) {
            throw new IllegalArgumentException("Ukupna kolicina u korpi prelazi dostupnu kolicinu!");
        }

        item.setKolicina(novaKolicina);
        cartItemRepository.save(item);

        return cartMapper.toModel(cart);
    }

    public CartModel updateCartItem(String username, Integer idGadget, Integer kolicina) {
        if(kolicina < 1) {
            throw new IllegalArgumentException("Minimalna kolicina mora biti 1!");
        }

        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));
        Gadget gadget = gadgetRepository.findById(idGadget)
                .orElseThrow(() -> new RuntimeException("Gadget nije pronadjen"));

        if(kolicina > gadget.getKolicina()) {
            throw new IllegalArgumentException("Trazena kolicina prelazi dostupnu kolicinu!");
        }

        Cart cart = cartRepository.findByKorisnik(korisnik)
                .orElseThrow(() -> new RuntimeException("Korpa nije pronadjena"));

        CartItem item = cartItemRepository.findByCartAndGadgetId(cart.getId(), idGadget)
                .orElseThrow(() -> new RuntimeException("Stavka nije pronadjena u korpi"));

        item.setKolicina(kolicina);
        cartItemRepository.save(item);

        return cartMapper.toModel(cart);
    }

    public CartModel removeCartItem(String username, Integer idGadget) {
        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));
        Cart cart = cartRepository.findByKorisnik(korisnik)
                .orElseThrow(() -> new RuntimeException("Korpa nije pronadjena"));
        CartItem item = cartItemRepository.findByCartAndGadgetId(cart.getId(), idGadget)
                .orElseThrow(() -> new RuntimeException("Stavka nije pronadjena u korpi"));

        cartItemRepository.delete(item);

        return cartMapper.toModel(cart);
    }

    public void clearCart(String username) {
        Korisnik korisnik = korisnikRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));
        Cart cart = cartRepository.findByKorisnik(korisnik)
                .orElseThrow(() -> new RuntimeException("Korpa nije pronadjena"));

        List<CartItem> items = cartItemRepository.findByCart(cart);
        cartItemRepository.deleteAll(items);
    }
}
