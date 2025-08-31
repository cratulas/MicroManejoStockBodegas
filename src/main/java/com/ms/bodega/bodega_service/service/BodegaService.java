package com.ms.bodega.bodega_service.service;

import com.ms.bodega.bodega_service.dto.BodegaDto;
import com.ms.bodega.bodega_service.model.Bodega;
import com.ms.bodega.bodega_service.repository.BodegaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BodegaService {

    private final BodegaRepository repo;

    public BodegaService(BodegaRepository repo) {
        this.repo = repo;
    }

    public BodegaDto create(BodegaDto dto) {
        Bodega b = Bodega.builder()
                .nombre(dto.getNombre())
                .direccion(dto.getDireccion())
                .activo(dto.getActivo() == null ? "S" : dto.getActivo())
                .build();
        Bodega saved = repo.save(b);
        return toDto(saved);
    }

    public List<BodegaDto> listAll() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public BodegaDto findById(Long id) {
        return repo.findById(id).map(this::toDto).orElse(null);
    }

    @Transactional
    public BodegaDto update(Long id, BodegaDto dto) {
        return repo.findById(id).map(b -> {
            if (dto.getNombre() != null) b.setNombre(dto.getNombre());
            if (dto.getDireccion() != null) b.setDireccion(dto.getDireccion());
            if (dto.getActivo() != null) b.setActivo(dto.getActivo());
            return toDto(repo.save(b));
        }).orElse(null);
    }

    @Transactional
    public boolean softDelete(Long id) {
        return repo.findById(id).map(b -> {
            b.setActivo("N");
            repo.save(b);
            return true;
        }).orElse(false);
    }

    private BodegaDto toDto(Bodega b) {
        return BodegaDto.builder()
                .id(b.getId())
                .nombre(b.getNombre())
                .direccion(b.getDireccion())
                .activo(b.getActivo())
                .build();
    }
}
