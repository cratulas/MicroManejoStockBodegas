package com.ms.bodega.bodega_service.controller;

import com.ms.bodega.bodega_service.dto.StockDto;
import com.ms.bodega.bodega_service.service.StockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    private final StockService service;

    public StockController(StockService service) {
        this.service = service;
    }

    @PostMapping("/asignar")
    public ResponseEntity<StockDto> asignar(@RequestBody StockDto dto) {
        StockDto res = service.assignStock(dto);
        return ResponseEntity.created(URI.create("/api/stock/" + res.getId())).body(res);
    }

    @GetMapping("/producto/{productoId}/bodega/{bodegaId}")
    public ResponseEntity<StockDto> getByProductAndBodega(@PathVariable Long productoId, @PathVariable Long bodegaId) {
        StockDto s = service.getStock(productoId, bodegaId);
        return s == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(s);
    }

    @GetMapping("/bodega/{bodegaId}")
    public ResponseEntity<List<StockDto>> listByBodega(@PathVariable Long bodegaId) {
        return ResponseEntity.ok(service.listByBodega(bodegaId));
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<StockDto>> listByProducto(@PathVariable Long productoId) {
        return ResponseEntity.ok(service.listByProducto(productoId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return service.deleteById(id) ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
