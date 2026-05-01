package org.example.compute_hardware_store.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.math.BigDecimal;

/**
 * Product JPA entity.
 *
 * Contains common fields (serial number, manufacturer, price, stock) and
 * additional fields for specific product types.
 */
@Entity
@Table(
        name = "products",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_products_serial_number", columnNames = "serial_number")
        }
)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ProductType type;

    @Column(name = "serial_number", nullable = false)
    private String serialNumber;

    @Column(name = "manufacturer", nullable = false)
    private String manufacturer;

    @Column(name = "price", nullable = false, precision = 19, scale = 2)
    private BigDecimal price;

    @Column(name = "stock", nullable = false)
    private int stock;

    @Enumerated(EnumType.STRING)
    @Column(name = "desktop_form_factor")
    private DesktopFormFactor desktopFormFactor;

    @Column(name = "laptop_size_inches")
    private Integer laptopSizeInches;

    @Column(name = "monitor_diagonal_inches")
    private Double monitorDiagonalInches;

    @Column(name = "hard_drive_capacity_gb")
    private Integer hardDriveCapacityGb;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProductType getType() {
        return type;
    }

    public void setType(ProductType type) {
        this.type = type;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public DesktopFormFactor getDesktopFormFactor() {
        return desktopFormFactor;
    }

    public void setDesktopFormFactor(DesktopFormFactor desktopFormFactor) {
        this.desktopFormFactor = desktopFormFactor;
    }

    public Integer getLaptopSizeInches() {
        return laptopSizeInches;
    }

    public void setLaptopSizeInches(Integer laptopSizeInches) {
        this.laptopSizeInches = laptopSizeInches;
    }

    public Double getMonitorDiagonalInches() {
        return monitorDiagonalInches;
    }

    public void setMonitorDiagonalInches(Double monitorDiagonalInches) {
        this.monitorDiagonalInches = monitorDiagonalInches;
    }

    public Integer getHardDriveCapacityGb() {
        return hardDriveCapacityGb;
    }

    public void setHardDriveCapacityGb(Integer hardDriveCapacityGb) {
        this.hardDriveCapacityGb = hardDriveCapacityGb;
    }
}
