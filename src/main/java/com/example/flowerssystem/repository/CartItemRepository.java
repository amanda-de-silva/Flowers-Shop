package com.example.flowerssystem.repository;

import com.example.flowerssystem.model.Cart;
import com.example.flowerssystem.model.CartItem;
import com.example.flowerssystem.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}