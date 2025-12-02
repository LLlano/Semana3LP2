package com.example.tarealp3s2.service.general.impl;

import com.example.tarealp3s2.dto.ProductoDTO;
import com.example.tarealp3s2.entity.Categoria;
import com.example.tarealp3s2.entity.Producto;
import com.example.tarealp3s2.mapper.ProductoMapper;
import com.example.tarealp3s2.repository.CategoriaRepository;
import com.example.tarealp3s2.repository.ProductoRepository;
import com.example.tarealp3s2.service.general.service.ProductoService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;

    @Override
    public List<ProductoDTO> findAll() throws ServiceException {
        List<Producto> list = productoRepository.findAll();
        return list.stream()
                .map(productoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProductoDTO> findById(long id) throws ServiceException {
        return productoRepository.findById(id)
                .map(productoMapper::toDto);
    }

    @Override
    public List<ProductoDTO> findByObject(ProductoDTO productoDTO) throws ServiceException {
        return List.of();
    }

    @Override
    @Transactional
    public ProductoDTO save(ProductoDTO productoDTO) throws ServiceException {
        Producto producto = productoMapper.toEntity(productoDTO);

        // Buscar y asignar la categoría completa
        Categoria categoria = categoriaRepository.findById(productoDTO.getCategoriaId())
                .orElseThrow(() -> new ServiceException("Categoría no encontrada"));
        producto.setCategoria(categoria);

        return productoMapper.toDto(productoRepository.save(producto));
    }

    @Override
    @Transactional
    public ProductoDTO update(ProductoDTO productoDTO) throws ServiceException {
        Optional<Producto> existingProducto = productoRepository.findById(productoDTO.getId());
        if (existingProducto.isPresent()) {
            Producto producto = existingProducto.get();
            producto.setNombre(productoDTO.getNombre());
            producto.setPrecio(productoDTO.getPrecio());
            producto.setStock(productoDTO.getStock());
            producto.setEstado(productoDTO.getEstado().charAt(0));

            if (productoDTO.getCategoriaId() != null &&
                    (producto.getCategoria() == null ||
                            !producto.getCategoria().getId().equals(productoDTO.getCategoriaId()))) {
                Categoria categoria = categoriaRepository.findById(productoDTO.getCategoriaId())
                        .orElseThrow(() -> new ServiceException("Categoría no encontrada"));
                producto.setCategoria(categoria);
            }

            return productoMapper.toDto(productoRepository.save(producto));
        }
        throw new ServiceException("Producto no encontrado");
    }

    @Override
    @Transactional
    public void deleteLogic(Long id) throws ServiceException {
        try {
            Producto producto = productoRepository.findById(id)
                    .orElseThrow(() -> new ServiceException("El producto con id " + id + " no existe"));
            producto.setEstado('I');
            productoRepository.save(producto);
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al intentar eliminar el producto con id " + id, e);
        }
    }
}