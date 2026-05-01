package org.example.compute_hardware_store.api.controller;

import jakarta.validation.Valid;
import org.example.compute_hardware_store.api.dto.ProductRequest;
import org.example.compute_hardware_store.api.dto.ProductResponse;
import org.example.compute_hardware_store.api.mapper.ProductMapper;
import org.example.compute_hardware_store.domain.Product;
import org.example.compute_hardware_store.domain.ProductType;
import org.example.compute_hardware_store.exception.BadProductRequestException;
import org.example.compute_hardware_store.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for product management.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Creates a new product.
     *
     * @param request product input data
     * @return created product
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request) {
        Product created = productService.create(request);
        return ProductMapper.toResponse(created);
    }

    /**
     * Updates an existing product by id.
     *
     * @param id product id
     * @param request new product data
     * @return updated product
     */
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable long id, @Valid @RequestBody ProductRequest request) {
        Product updated = productService.update(id, request);
        return ProductMapper.toResponse(updated);
    }

    /**
     * Returns a product by id.
     *
     * @param id product id
     * @return found product
     */
    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable long id) {
        return ProductMapper.toResponse(productService.getById(id));
    }

    /**
     * Returns a list of products of the specified type.
     *
     * @param type product type (value from {@link ProductType})
     * @return list of products
     */
    @GetMapping
    public List<ProductResponse> listByType(@RequestParam("type") String type) {
        ProductType productType;
        try {
            productType = ProductType.valueOf(type);
        } catch (IllegalArgumentException e) {
            throw new BadProductRequestException("Unknown type: " + type);
        }

        return productService.listByType(productType).stream()
                .map(ProductMapper::toResponse)
                .toList();
    }
}
