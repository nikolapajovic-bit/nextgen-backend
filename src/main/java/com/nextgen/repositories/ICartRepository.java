package com.nextgen.repositories;

import com.nextgen.entities.Cart;
import com.nextgen.entities.CartItem;
import com.nextgen.entities.Korisnik;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ICartRepository extends JpaRepository<Cart,Integer> {
    Optional<Cart> findByKorisnik(Korisnik korisnik);
    Optional<Cart> findByKorisnikId(Integer idKorisnik);
}