package org.example.compute_hardware_store.service;

import org.example.compute_hardware_store.api.dto.ProductRequest;
import org.example.compute_hardware_store.domain.DesktopFormFactor;
import org.example.compute_hardware_store.domain.Product;
import org.example.compute_hardware_store.domain.ProductType;
import org.example.compute_hardware_store.exception.BadProductRequestException;
import org.example.compute_hardware_store.exception.DuplicateSerialNumberException;
import org.example.compute_hardware_store.exception.ProductNotFoundException;
import org.example.compute_hardware_store.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void create_desktopComputer_requiresDesktopFormFactor() {
        ProductRequest request = new ProductRequest();
        request.setType("DESKTOP_COMPUTER");
        request.setSerialNumber("SN-1");
        request.setManufacturer("Dell");
        request.setPrice(new BigDecimal("1000.00"));
        request.setStock(1);

        assertThrows(BadProductRequestException.class, () -> productService.create(request));
    }

    @Test
    void create_desktopComputer_mapsFields() {
        ProductRequest request = new ProductRequest();
        request.setType("DESKTOP_COMPUTER");
        request.setSerialNumber("SN-1");
        request.setManufacturer("Dell");
        request.setPrice(new BigDecimal("1000.00"));
        request.setStock(10);
        request.setDesktopFormFactor("NETTOP");

        Product saved = new Product();
        saved.setId(1L);
        when(productRepository.save(any(Product.class))).thenReturn(saved);

        Product result = productService.create(request);
        assertNotNull(result);
        assertEquals(1L, result.getId());

        ArgumentCaptor<Product> captor = ArgumentCaptor.forClass(Product.class);
        verify(productRepository).save(captor.capture());
        Product toSave = captor.getValue();

        assertEquals(ProductType.DESKTOP_COMPUTER, toSave.getType());
        assertEquals("SN-1", toSave.getSerialNumber());
        assertEquals("Dell", toSave.getManufacturer());
        assertEquals(new BigDecimal("1000.00"), toSave.getPrice());
        assertEquals(10, toSave.getStock());
        assertEquals(DesktopFormFactor.NETTOP, toSave.getDesktopFormFactor());
    }

    @Test
    void create_duplicateSerial_throwsConflict() {
        ProductRequest request = new ProductRequest();
        request.setType("MONITOR");
        request.setSerialNumber("SN-dup");
        request.setManufacturer("Samsung");
        request.setPrice(new BigDecimal("300.00"));
        request.setStock(1);
        request.setMonitorDiagonalInches(27.0);

        doThrow(new DataIntegrityViolationException("dup")).when(productRepository).save(any(Product.class));

        assertThrows(DuplicateSerialNumberException.class, () -> productService.create(request));
    }

    @Test
    void update_notFound_throws() {
        when(productRepository.findById(100L)).thenReturn(Optional.empty());

        ProductRequest request = new ProductRequest();
        request.setType("MONITOR");
        request.setSerialNumber("SN-1");
        request.setManufacturer("Samsung");
        request.setPrice(new BigDecimal("300.00"));
        request.setStock(1);
        request.setMonitorDiagonalInches(27.0);

        assertThrows(ProductNotFoundException.class, () -> productService.update(100L, request));
    }

    @Test
    void listByType_delegatesToRepository() {
        when(productRepository.findAllByType(ProductType.LAPTOP)).thenReturn(List.of(new Product()));

        List<Product> result = productService.listByType(ProductType.LAPTOP);
        assertEquals(1, result.size());
    }
}
