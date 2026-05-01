package org.example.compute_hardware_store.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Request DTO for creating/updating a product via the REST API.
 */
@Getter
@Setter
public class ProductRequest {

    @NotNull
    private String type;

    @NotBlank
    private String serialNumber;

    @NotBlank
    private String manufacturer;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal price;

    @Min(0)
    private int stock;

    private String desktopFormFactor;

    private Integer laptopSizeInches;

    private Double monitorDiagonalInches;

    private Integer hardDriveCapacityGb;
}
