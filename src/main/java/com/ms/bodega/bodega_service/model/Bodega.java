package com.ms.bodega.bodega_service.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "BODEGA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bodega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NOMBRE", length = 100, nullable = false)
    private String nombre;

    @Column(name = "DIRECCION", length = 200)
    private String direccion;

    @Column(name = "ACTIVO", length = 1)
    private String activo = "S";

    @Column(name = "CREADO_EN")
    private LocalDate creadoEn;
    
    @PrePersist
    public void prePersist() {
        if (this.creadoEn == null) this.creadoEn = LocalDate.now();
        if (this.activo == null) this.activo = "S";
    }
}
