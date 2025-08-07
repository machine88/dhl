package org.example.dhl.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dhl.dto.PackageDTO;
import org.example.dhl.service.PackageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packages")
@RequiredArgsConstructor
public class PackageController {

    private final PackageService service;

    @PostMapping
    public ResponseEntity<PackageDTO> createPackage(@Valid @RequestBody PackageDTO packages) {
        PackageDTO savedPackage = service.createPackage(packages);
        return ResponseEntity.status(201).body(savedPackage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PackageDTO> getPackageById(@PathVariable long id) {
        PackageDTO pkg = service.findPackage(id);
        return ResponseEntity.ok(pkg);
    }

    @GetMapping
    public ResponseEntity<List<PackageDTO>> findAllPackages() {
        List<PackageDTO> packages = service.findPackages();
        return ResponseEntity.ok(packages);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePackage(@PathVariable long id) {
        service.deletePackage(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PackageDTO> updatePackage(@PathVariable long id, @Valid @RequestBody PackageDTO packages) {
        PackageDTO updated = service.updatePackage(id, packages);
        return ResponseEntity.ok(updated);
    }
}