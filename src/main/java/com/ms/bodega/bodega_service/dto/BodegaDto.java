package com.ms.bodega.bodega_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BodegaDto {
    private Long id;
    private String nombre;
    private String direccion;
    private String activo;
}
