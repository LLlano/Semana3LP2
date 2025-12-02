package com.example.tarealp3s2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaDTO {
    private Long id;

    @NotBlank(message = "{NotBlank.categoriaDTO.descripcion}")
    private String descripcion;

    @NotBlank(message = "{NotBlank.categoriaDTO.estado}")
    @Pattern(regexp = "^[AI]$", message = "{Pattern.categoriaDTO.estado}")
    private String estado;
}