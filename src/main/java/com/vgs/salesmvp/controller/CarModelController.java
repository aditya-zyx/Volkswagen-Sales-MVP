// CarModelController.java
package com.vgs.salesmvp.controller;

import com.vgs.salesmvp.model.CarModel;
import com.vgs.salesmvp.service.CarModelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/models")
public class CarModelController {

    private final CarModelService carModelService;

    public CarModelController(CarModelService carModelService) {
        this.carModelService = carModelService;
    }

    /**
     * GET /api/models
     * Optional query param: region
     */
    @GetMapping
    public ResponseEntity<List<CarModel>> listModels(@RequestParam(value = "region", required = false) String region) {
        List<CarModel> models = (region == null || region.isBlank())
                ? carModelService.getAllModels()
                : carModelService.getModelsByRegion(region);
        return ResponseEntity.ok(models);
    }

    /**
     * GET /api/models/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<CarModel> getModel(@PathVariable("id") Long id) {
        return carModelService.getModelById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * POST /api/models
     * Create or update a car model (simple save endpoint)
     */
    @PostMapping
    public ResponseEntity<CarModel> createModel(@Valid @RequestBody CarModel model) {
        CarModel saved = carModelService.saveModel(model);
        // return 201 Created with Location header
        return ResponseEntity.created(URI.create("/api/models/" + saved.getId())).body(saved);
    }

    @GetMapping("/by-region")
    public List<CarModel> byRegion(@RequestParam String region) {
        return carModelService.getByRegion(region);
    }

    /**
     * DELETE /api/models/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModel(@PathVariable("id") Long id) {
        carModelService.deleteModel(id);
        return ResponseEntity.noContent().build();
    }
}
