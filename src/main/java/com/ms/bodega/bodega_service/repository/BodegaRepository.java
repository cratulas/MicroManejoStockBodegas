package com.ms.bodega.bodega_service.repository;

import com.ms.bodega.bodega_service.model.Bodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BodegaRepository extends JpaRepository<Bodega, Long> {
    Optional<Bodega> findByNombreIgnoreCase(String nombre);
}
