package com.example.tarealp3s2.mapper;

import com.example.tarealp3s2.dto.ProductoDTO;
import com.example.tarealp3s2.entity.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    @Mapping(source = "categoria.id", target = "categoriaId")
    @Mapping(source = "categoria.descripcion", target = "categoriaDescripcion")
    @Mapping(source = "estado", target = "estado", qualifiedByName = "charToString")
    ProductoDTO toDto(Producto producto);

    @Mapping(source = "categoriaId", target = "categoria.id")
    @Mapping(source = "estado", target = "estado", qualifiedByName = "stringToChar")
    @Mapping(target = "categoria.descripcion", ignore = true)
    Producto toEntity(ProductoDTO productoDTO);

    @Named("charToString")
    default String charToString(Character character) {
        return character != null ? character.toString() : null;
    }

    @Named("stringToChar")
    default Character stringToChar(String string) {
        return string != null && !string.isEmpty() ? string.charAt(0) : null;
    }
}