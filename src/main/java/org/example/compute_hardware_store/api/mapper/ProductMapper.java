package org.example.compute_hardware_store.api.mapper;

import org.example.compute_hardware_store.api.dto.ProductResponse;
import org.example.compute_hardware_store.domain.Product;

/**
 * Mapper for converting a product domain entity to a response DTO.
 */
public final class ProductMapper {

    private ProductMapper() {
    }

    /**
     * Converts a {@link Product} entity to {@link ProductResponse}.
     *
     * @param entity product entity
     * @return API response DTO
     */
    public static ProductResponse toResponse(Product entity) {
        ProductResponse response = new ProductResponse();
        response.setId(entity.getId());
        response.setType(entity.getType().name());
        response.setSerialNumber(entity.getSerialNumber());
        response.setManufacturer(entity.getManufacturer());
        response.setPrice(entity.getPrice());
        response.setStock(entity.getStock());
        if (entity.getDesktopFormFactor() != null) {
            response.setDesktopFormFactor(entity.getDesktopFormFactor().name());
        }
        response.setLaptopSizeInches(entity.getLaptopSizeInches());
        response.setMonitorDiagonalInches(entity.getMonitorDiagonalInches());
        response.setHardDriveCapacityGb(entity.getHardDriveCapacityGb());
        return response;
    }
}
