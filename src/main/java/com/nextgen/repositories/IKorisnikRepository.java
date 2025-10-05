package com.nextgen.repositories;

import com.nextgen.entities.Korisnik;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IKorisnikRepository extends JpaRepository<Korisnik, Integer> {
    Optional<Korisnik> findByUsername(String username);
}
