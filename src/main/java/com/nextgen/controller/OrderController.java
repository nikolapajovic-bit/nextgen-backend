package com.nextgen.controller;

import com.nextgen.model.CheckoutRequest;
import com.nextgen.model.OrderModel;
import com.nextgen.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/all")
    public ResponseEntity<List<OrderModel>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/korisnik/{idKorisnik}")
    public ResponseEntity<List<OrderModel>> getOrdersByUser(@PathVariable Integer idKorisnik) {
        return ResponseEntity.ok(orderService.getOrdersByKorisnikId(idKorisnik));
    }

    @PostMapping("/checkout/{idKorisnik}")
    public ResponseEntity<Void> createOrderFromCart(
            @PathVariable Integer idKorisnik,
            @RequestBody CheckoutRequest request
    ) {
        orderService.createOrderFromCart(idKorisnik, request);
        return ResponseEntity.ok().build();
    }
}
