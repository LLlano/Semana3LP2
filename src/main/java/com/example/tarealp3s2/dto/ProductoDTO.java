package com.example.tarealp3s2.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {
    private Long id;

    @NotBlank(message = "{NotBlank.productoDTO.nombre}")
    private String nombre;

    @NotNull(message = "{NotNull.productoDTO.precio}")
    @DecimalMin(value = "0.0", message = "{DecimalMin.productoDTO.precio}")
    private BigDecimal precio;

    @NotNull(message = "{NotNull.productoDTO.stock}")
    @Min(value = 0, message = "{Min.productoDTO.stock}")
    private Integer stock;

    @NotBlank(message = "{NotBlank.productoDTO.estado}")
    @Pattern(regexp = "^[AI]$", message = "{Pattern.productoDTO.estado}")
    private String estado;

    @NotNull(message = "{NotNull.productoDTO.categoriaID}")
    private Long categoriaId;

    private String categoriaDescripcion;
}