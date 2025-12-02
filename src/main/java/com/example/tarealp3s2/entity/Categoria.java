package com.example.tarealp3s2.entity;

import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper=false)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="TBL_CATEGORIAS")
public class Categoria {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Builder.Default
    private Long id=0L;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "ESTADO", nullable = false, length = 1)
    private Character estado;
}
