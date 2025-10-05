package com.nextgen.repositories;

import com.nextgen.entities.Uloga;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUlogaRepository extends JpaRepository<Uloga, Integer> {
    Optional<Uloga> findByUloga(String uloga);
}
