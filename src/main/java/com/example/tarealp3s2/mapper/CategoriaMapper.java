package com.example.tarealp3s2.mapper;

import com.example.tarealp3s2.dto.CategoriaDTO;
import com.example.tarealp3s2.entity.Categoria;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    CategoriaDTO toDto(Categoria categoria);
    Categoria toEntity(CategoriaDTO dto);
    List<CategoriaDTO> toDtoList(List<Categoria> categorias);
}
