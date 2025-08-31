package com.ms.bodega.bodega_service.service;

import com.ms.bodega.bodega_service.dto.StockDto;
import com.ms.bodega.bodega_service.model.StockBodega;
import com.ms.bodega.bodega_service.repository.StockBodegaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockService {

    private final StockBodegaRepository repo;

    public StockService(StockBodegaRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public StockDto assignStock(StockDto dto) {
        return repo.findByProductoIdAndBodegaId(dto.getProductoId(), dto.getBodegaId())
                .map(existing -> {
                    existing.setStock(dto.getStock());
                    return toDto(repo.save(existing));
                }).orElseGet(() -> {
                    StockBodega s = StockBodega.builder()
                            .productoId(dto.getProductoId())
                            .bodegaId(dto.getBodegaId())
                            .stock(dto.getStock() == null ? 0 : dto.getStock())
                            .build();
                    return toDto(repo.save(s));
                });
    }

    public StockDto getStock(Long productoId, Long bodegaId) {
        return repo.findByProductoIdAndBodegaId(productoId, bodegaId).map(this::toDto).orElse(null);
    }

    public List<StockDto> listByBodega(Long bodegaId) {
        return repo.findByBodegaId(bodegaId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<StockDto> listByProducto(Long productoId) {
        return repo.findByProductoId(productoId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional
    public boolean deleteById(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }

    private StockDto toDto(StockBodega s) {
        return StockDto.builder()
                .id(s.getId())
                .productoId(s.getProductoId())
                .bodegaId(s.getBodegaId())
                .stock(s.getStock())
                .build();
    }
}
