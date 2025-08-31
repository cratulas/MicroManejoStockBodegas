package com.ms.bodega.bodega_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockDto {
    private Long id;
    private Long productoId;
    private Long bodegaId;
    private Integer stock;
}
