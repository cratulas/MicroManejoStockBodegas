package com.ms.bodega.bodega_service.repository;

import com.ms.bodega.bodega_service.model.StockBodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockBodegaRepository extends JpaRepository<StockBodega, Long> {
    Optional<StockBodega> findByProductoIdAndBodegaId(Long productoId, Long bodegaId);
    List<StockBodega> findByBodegaId(Long bodegaId);
    List<StockBodega> findByProductoId(Long productoId);
}
