package com.nextgen.repositories;

import com.nextgen.entities.Gadget;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IGadgetRepository extends JpaRepository<Gadget, Integer> {

}
