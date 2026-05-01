package org.example.compute_hardware_store.service;

import lombok.extern.slf4j.Slf4j;
import org.example.compute_hardware_store.api.dto.ProductRequest;
import org.example.compute_hardware_store.domain.DesktopFormFactor;
import org.example.compute_hardware_store.domain.Product;
import org.example.compute_hardware_store.domain.ProductType;
import org.example.compute_hardware_store.exception.BadProductRequestException;
import org.example.compute_hardware_store.exception.DuplicateSerialNumberException;
import org.example.compute_hardware_store.exception.ProductNotFoundException;
import org.example.compute_hardware_store.repository.ProductRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for product management.
 *
 * Contains business validations by product type and persistence/read operations.
 */
@Service
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Creates a new product.
     *
     * @param request product data
     * @return persisted product entity
     */
    @Transactional
    public Product create(ProductRequest request) {
        log.info("Creating product: type={}, serialNumber={}", request.getType(), request.getSerialNumber());
        Product entity = new Product();
        try {
            applyRequest(entity, request);
        } catch (BadProductRequestException e) {
            log.warn("Invalid product create request: type={}, serialNumber={}, message={}", request.getType(), request.getSerialNumber(), e.getMessage());
            throw e;
        }

        try {
            Product saved = productRepository.save(entity);
            log.info("Product created: id={}, type={}, serialNumber={}", saved.getId(), entity.getType(), entity.getSerialNumber());
            return saved;
        } catch (DataIntegrityViolationException e) {
            log.warn("Duplicate serial number on create: serialNumber={}", request.getSerialNumber());
            throw new DuplicateSerialNumberException(request.getSerialNumber());
        }
    }

    /**
     * Updates a product by id.
     *
     * @param id product id
     * @param request new product data
     * @return updated product entity
     */
    @Transactional
    public Product update(long id, ProductRequest request) {
        log.info("Updating product: id={}, type={}, serialNumber={}", id, request.getType(), request.getSerialNumber());
        Product entity = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Product not found for update: id={}", id);
                    return new ProductNotFoundException(id);
                });

        try {
            applyRequest(entity, request);
        } catch (BadProductRequestException e) {
            log.warn("Invalid product update request: id={}, type={}, serialNumber={}, message={}", id, request.getType(), request.getSerialNumber(), e.getMessage());
            throw e;
        }

        try {
            Product saved = productRepository.save(entity);
            log.info("Product updated: id={}, type={}, serialNumber={}", saved.getId(), entity.getType(), entity.getSerialNumber());
            return saved;
        } catch (DataIntegrityViolationException e) {
            log.warn("Duplicate serial number on update: id={}, serialNumber={}", id, request.getSerialNumber());
            throw new DuplicateSerialNumberException(request.getSerialNumber());
        }
    }

    /**
     * Returns a product by id.
     *
     * @param id product id
     * @return found product entity
     */
    @Transactional(readOnly = true)
    public Product getById(long id) {
        log.info("Getting product by id: id={}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Product not found: id={}", id);
                    return new ProductNotFoundException(id);
                });
    }

    /**
     * Returns all products of the specified type.
     *
     * @param type product type
     * @return list of products
     */
    @Transactional(readOnly = true)
    public List<Product> listByType(ProductType type) {
        log.info("Listing products by type: type={}", type);
        return productRepository.findAllByType(type);
    }

    private static void applyRequest(Product entity, ProductRequest request) {
        ProductType type = parseProductType(request.getType());

        entity.setType(type);
        entity.setSerialNumber(request.getSerialNumber());
        entity.setManufacturer(request.getManufacturer());
        entity.setPrice(request.getPrice());
        entity.setStock(request.getStock());

        entity.setDesktopFormFactor(null);
        entity.setLaptopSizeInches(null);
        entity.setMonitorDiagonalInches(null);
        entity.setHardDriveCapacityGb(null);

        if (type == ProductType.DESKTOP_COMPUTER) {
            if (request.getDesktopFormFactor() == null || request.getDesktopFormFactor().isBlank()) {
                throw new BadProductRequestException("desktopFormFactor is required for DESKTOP_COMPUTER");
            }
            entity.setDesktopFormFactor(parseDesktopFormFactor(request.getDesktopFormFactor()));
            return;
        }

        if (type == ProductType.LAPTOP) {
            Integer size = request.getLaptopSizeInches();
            if (size == null) {
                throw new BadProductRequestException("laptopSizeInches is required for LAPTOP");
            }
            if (size != 13 && size != 14 && size != 15 && size != 17) {
                throw new BadProductRequestException("laptopSizeInches must be one of 13, 14, 15, 17");
            }
            entity.setLaptopSizeInches(size);
            return;
        }

        if (type == ProductType.MONITOR) {
            Double diagonal = request.getMonitorDiagonalInches();
            if (diagonal == null) {
                throw new BadProductRequestException("monitorDiagonalInches is required for MONITOR");
            }
            if (diagonal <= 0) {
                throw new BadProductRequestException("monitorDiagonalInches must be > 0");
            }
            entity.setMonitorDiagonalInches(diagonal);
            return;
        }

        if (type == ProductType.HARD_DRIVE) {
            Integer capacity = request.getHardDriveCapacityGb();
            if (capacity == null) {
                throw new BadProductRequestException("hardDriveCapacityGb is required for HARD_DRIVE");
            }
            if (capacity <= 0) {
                throw new BadProductRequestException("hardDriveCapacityGb must be > 0");
            }
            entity.setHardDriveCapacityGb(capacity);
        }
    }

    private static ProductType parseProductType(String rawType) {
        try {
            return ProductType.valueOf(rawType);
        } catch (IllegalArgumentException e) {
            throw new BadProductRequestException("Unknown type: " + rawType);
        }
    }

    private static DesktopFormFactor parseDesktopFormFactor(String raw) {
        try {
            return DesktopFormFactor.valueOf(raw);
        } catch (IllegalArgumentException e) {
            throw new BadProductRequestException("Unknown desktopFormFactor: " + raw);
        }
    }
}
