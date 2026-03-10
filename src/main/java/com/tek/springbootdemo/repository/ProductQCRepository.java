package com.tek.springbootdemo.repository;

import com.tek.springbootdemo.entity.ProductQC;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProductQCRepository extends JpaRepository<ProductQC, Integer> {
//    Optional<ProductQC> findProductQCByCategory(String category);

    Optional<ProductQC> findById(UUID productId);
}
