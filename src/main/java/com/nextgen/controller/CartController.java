package com.nextgen.controller;

import com.nextgen.model.CartModel;
import com.nextgen.services.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('User')")
@CrossOrigin("*")
public class CartController {
    private final CartService cartService;

    @GetMapping("/all")
    public ResponseEntity<CartModel> getCart(Principal principal) {
        return ResponseEntity.ok(cartService.getCartForUser(principal.getName()));
    }

    @PostMapping("/add")
    public ResponseEntity<CartModel> addToCart(
            Principal principal,
            @RequestParam Integer idGadget,
            @RequestParam Integer kolicina
    ) {
        return ResponseEntity.ok(cartService.addToCart(principal.getName(), idGadget, kolicina));
    }

    @PutMapping("/update")
    public ResponseEntity<CartModel> updateCartItem(
            Principal principal,
            @RequestParam Integer idGadget,
            @RequestParam Integer kolicina
    ) {
        return ResponseEntity.ok(cartService.updateCartItem(principal.getName(), idGadget, kolicina));
    }

    @DeleteMapping("/remove")
    public ResponseEntity<CartModel> removeCartItem(
            Principal principal,
            @RequestParam Integer idGadget
    ) {
        return ResponseEntity.ok(cartService.removeCartItem(principal.getName(), idGadget));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearCart(Principal principal) {
        cartService.clearCart(principal.getName());
        return ResponseEntity.noContent().build();
    }
}
