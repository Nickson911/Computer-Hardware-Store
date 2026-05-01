package org.example.compute_hardware_store.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Response DTO used to represent a product in the REST API.
 */
@Getter
@Setter
public class ProductResponse {

    private Long id;
    private String type;
    private String serialNumber;
    private String manufacturer;
    private BigDecimal price;
    private int stock;
    private String desktopFormFactor;
    private Integer laptopSizeInches;
    private Double monitorDiagonalInches;
    private Integer hardDriveCapacityGb;
}
