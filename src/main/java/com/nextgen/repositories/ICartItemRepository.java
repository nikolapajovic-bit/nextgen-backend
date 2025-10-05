package com.nextgen.repositories;

import com.nextgen.entities.Cart;
import com.nextgen.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ICartItemRepository extends JpaRepository<CartItem, Integer> {

    @Query("SELECT ci FROM CartItem ci WHERE ci.cart.id = :idCart AND ci.gadget.id = :idGadget")
    Optional<CartItem> findByCartAndGadgetId(Integer idCart, Integer idGadget);

    List<CartItem> findByCart(Cart cart);
}
