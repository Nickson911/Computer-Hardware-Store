package org.example.compute_hardware_store.repository;

import org.example.compute_hardware_store.domain.Product;
import org.example.compute_hardware_store.domain.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository for accessing products in the database.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Returns a list of products by type.
     *
     * @param type product type
     * @return list of products of the specified type
     */
    List<Product> findAllByType(ProductType type);
}
