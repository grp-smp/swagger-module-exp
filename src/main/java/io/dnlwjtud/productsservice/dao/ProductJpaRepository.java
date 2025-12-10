package io.dnlwjtud.productsservice.dao;

import io.dnlwjtud.productsservice.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductJpaRepository extends JpaRepository<Products, Long> {
}
