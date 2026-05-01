package org.example.compute_hardware_store.api.controller;

import org.example.compute_hardware_store.api.exception.ApiExceptionHandler;
import org.example.compute_hardware_store.domain.DesktopFormFactor;
import org.example.compute_hardware_store.domain.Product;
import org.example.compute_hardware_store.domain.ProductType;
import org.example.compute_hardware_store.exception.DuplicateSerialNumberException;
import org.example.compute_hardware_store.exception.ProductNotFoundException;
import org.example.compute_hardware_store.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ProductControllerTest {

    private MockMvc createMockMvc(ProductService productService) {
        return MockMvcBuilders
                .standaloneSetup(new ProductController(productService))
                .setControllerAdvice(new ApiExceptionHandler())
                .setMessageConverters(new MappingJackson2HttpMessageConverter())
                .build();
    }

    @Test
    void post_withTextPlain_returns415() throws Exception {
        ProductService productService = mock(ProductService.class);
        MockMvc mockMvc = createMockMvc(productService);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.TEXT_PLAIN)
                        .content("hello"))
                .andExpect(status().isUnsupportedMediaType());
    }

    @Test
    void create_returns201_andBody() throws Exception {
        ProductService productService = mock(ProductService.class);
        MockMvc mockMvc = createMockMvc(productService);

        Product created = new Product();
        created.setId(1L);
        created.setType(ProductType.DESKTOP_COMPUTER);
        created.setSerialNumber("SN-1");
        created.setManufacturer("Dell");
        created.setPrice(new BigDecimal("1000.00"));
        created.setStock(10);
        created.setDesktopFormFactor(DesktopFormFactor.DESKTOP);

        when(productService.create(any())).thenReturn(created);

        String body = "{\"type\":\"DESKTOP_COMPUTER\",\"serialNumber\":\"SN-1\",\"manufacturer\":\"Dell\",\"price\":1000.00,\"stock\":10,\"desktopFormFactor\":\"DESKTOP\"}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.type").value("DESKTOP_COMPUTER"))
                .andExpect(jsonPath("$.serialNumber").value("SN-1"));
    }

    @Test
    void listByType_unknownType_returns400() throws Exception {
        ProductService productService = mock(ProductService.class);
        MockMvc mockMvc = createMockMvc(productService);

        mockMvc.perform(get("/api/products")
                        .param("type", "UNKNOWN"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("BAD_REQUEST"));
    }

    @Test
    void getById_notFound_returns404() throws Exception {
        ProductService productService = mock(ProductService.class);
        MockMvc mockMvc = createMockMvc(productService);

        when(productService.getById(99L)).thenThrow(new ProductNotFoundException(99L));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("NOT_FOUND"));
    }

    @Test
    void create_duplicateSerial_returns409() throws Exception {
        ProductService productService = mock(ProductService.class);
        MockMvc mockMvc = createMockMvc(productService);

        when(productService.create(any())).thenThrow(new DuplicateSerialNumberException("SN-dup"));

        String body = "{\"type\":\"MONITOR\",\"serialNumber\":\"SN-dup\",\"manufacturer\":\"Samsung\",\"price\":300.00,\"stock\":1,\"monitorDiagonalInches\":27.0}";

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.code").value("CONFLICT"));
    }

    @Test
    void listByType_returns200() throws Exception {
        ProductService productService = mock(ProductService.class);
        MockMvc mockMvc = createMockMvc(productService);

        Product p = new Product();
        p.setId(1L);
        p.setType(ProductType.LAPTOP);
        p.setSerialNumber("SN-10");
        p.setManufacturer("Lenovo");
        p.setPrice(new BigDecimal("1200.00"));
        p.setStock(2);
        p.setLaptopSizeInches(15);

        when(productService.listByType(eq(ProductType.LAPTOP))).thenReturn(List.of(p));

        mockMvc.perform(get("/api/products")
                        .param("type", "LAPTOP"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].type").value("LAPTOP"));
    }
}
