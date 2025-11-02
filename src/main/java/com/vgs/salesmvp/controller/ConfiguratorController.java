package com.vgs.salesmvp.controller;


import com.vgs.salesmvp.dto.ConfigurationRequest;
import com.vgs.salesmvp.dto.PriceBreakdownResponse;
import com.vgs.salesmvp.model.ConfigurationEntity;
import com.vgs.salesmvp.service.ConfiguratorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/configurator")
public class ConfiguratorController {

    private final ConfiguratorService configuratorService;

    public ConfiguratorController(ConfiguratorService configuratorService) {
        this.configuratorService = configuratorService;
    }

    /**
     * POST /api/configurator
     * Create and persist a configuration.
     * Returns the saved ConfigurationEntity (including generated id).
     */
    @PostMapping
    public ResponseEntity<ConfigurationEntity> createConfiguration(@Valid @RequestBody ConfigurationRequest request) {
        ConfigurationEntity saved = configuratorService.createConfiguration(request);
        return ResponseEntity.created(URI.create("/api/configurator/" + saved.getId())).body(saved);
    }

    /**
     * GET /api/configurator/{id}/price
     * Returns the price breakdown for a saved configuration.
     */
    @GetMapping("/{id}/price")
    public ResponseEntity<PriceBreakdownResponse> getPriceBreakdown(@PathVariable("id") Long configurationId) {
        PriceBreakdownResponse resp = configuratorService.getPriceBreakdown(configurationId);
        return ResponseEntity.ok(resp);
    }

    /**
     * (Optional) If you want a calculate-only endpoint that doesn't persist,
     * we can add it, but the service currently creates/persists configurations and
     * reads breakdown by id. If you'd like calculate-only, I can add a method
     * to the service and controller for that.
     */
}
