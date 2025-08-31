package com.ms.bodega.bodega_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "STOCK_BODEGA",
       uniqueConstraints = {@UniqueConstraint(columnNames = {"PRODUCTO_ID","BODEGA_ID"})})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockBodega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "PRODUCTO_ID", nullable = false)
    private Long productoId;

    @Column(name = "BODEGA_ID", nullable = false)
    private Long bodegaId;

    @Column(name = "STOCK")
    private Integer stock = 0;
}
