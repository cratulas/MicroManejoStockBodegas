package com.ms.bodega.bodega_service.controller;

import com.ms.bodega.bodega_service.dto.BodegaDto;
import com.ms.bodega.bodega_service.service.BodegaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/bodegas")
public class BodegaController {

    private final BodegaService service;

    public BodegaController(BodegaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BodegaDto> create(@RequestBody BodegaDto dto) {
        BodegaDto created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/bodegas/" + created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<BodegaDto>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BodegaDto> getById(@PathVariable Long id) {
        BodegaDto dto = service.findById(id);
        return dto == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BodegaDto> update(@PathVariable Long id, @RequestBody BodegaDto dto) {
        BodegaDto updated = service.update(id, dto);
        return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> softDelete(@PathVariable Long id) {
        boolean ok = service.softDelete(id);
        return ok ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
