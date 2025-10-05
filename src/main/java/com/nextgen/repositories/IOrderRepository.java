package com.nextgen.repositories;

import com.nextgen.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IOrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByKorisnik_Id(Integer idKorisnik);
}
