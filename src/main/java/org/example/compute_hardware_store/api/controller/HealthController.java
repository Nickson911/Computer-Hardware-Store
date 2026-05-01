package org.example.compute_hardware_store.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Simple controller for application health checks.
 */
@RestController
public class HealthController {

    /**
     * Returns "OK" when the application is running.
     *
     * @return "OK"
     */
    @GetMapping("/")
    public String root() {
        return "OK";
    }
}
