package com.web.rest.service.impl;

import com.web.rest.dto.ProductoDTO;
import com.web.rest.dto.ProductoMasVendidoDTO;
import com.web.rest.dto.ProductoResponseDTO;
import com.web.rest.exception.ResourceNotFoundException;
import com.web.rest.model.Categoria;
import com.web.rest.model.Producto;
import com.web.rest.repository.CategoriaRepository;
import com.web.rest.repository.DetallePedidoRepository;
import com.web.rest.repository.ProductoRepository;
import com.web.rest.service.ProductoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    private ProductoResponseDTO convertToDto(Producto producto) {

        ProductoResponseDTO dto = new ProductoResponseDTO();

        dto.setId(producto.getId());
        dto.setCodigo(producto.getCodigo());
        dto.setNombre(producto.getNombre());
        dto.setMarca(producto.getMarca());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        dto.setImagenUrl(producto.getImagenUrl());

        if (producto.getCategoria() != null) {

            dto.setCategoria(
                    new ProductoResponseDTO.CategoriaSimpleDTO(
                            producto.getCategoria().getId(),
                            producto.getCategoria().getNombre(),
                            producto.getCategoria().getDescripcion()
                    )
            );

            dto.setIdCategoria(
                    producto.getCategoria().getId()
            );
        }

        dto.setCreatedAt(producto.getCreatedAt());
        dto.setUpdatedAt(producto.getUpdatedAt());

        return dto;
    }

    @Override
    public List<ProductoResponseDTO> getAllProductos() {

        return productoRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoResponseDTO getProductoById(Integer id) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Producto no encontrado con ID: " + id
                        )
                );

        return convertToDto(producto);
    }

    @Override
    public List<ProductoResponseDTO> getProductosByCategoria(
            Integer idCategoria) {

        if (!categoriaRepository.existsById(idCategoria)) {
            throw new ResourceNotFoundException(
                    "Categoría no encontrada con ID: " + idCategoria
            );
        }

        return productoRepository
                .findByCategoria_Id(idCategoria)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductoResponseDTO> buscarProductos(String termino) {

        if (termino == null || termino.trim().isEmpty()) {
            return getAllProductos();
        }

        String terminoBusqueda = termino.trim();

        return productoRepository
                .findByNombreContainingIgnoreCaseOrMarcaContainingIgnoreCaseOrCodigoContainingIgnoreCaseOrDescripcionContainingIgnoreCase(
                        terminoBusqueda,
                        terminoBusqueda,
                        terminoBusqueda,
                        terminoBusqueda
                )
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoResponseDTO saveProducto(
            ProductoDTO productoDTO) {

        Producto producto;

        /*
         * ACTUALIZACIÓN
         */
        if (productoDTO.getId() != null) {

            producto = productoRepository
                    .findById(productoDTO.getId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Producto no encontrado con ID: "
                                            + productoDTO.getId()
                            )
                    );

            /*
             * Si se modificó el código,
             * verificar que no pertenezca a otro producto.
             */
            if (!producto.getCodigo()
                    .equalsIgnoreCase(productoDTO.getCodigo())) {

                Optional<Producto> productoConMismoCodigo =
                        productoRepository.findByCodigoIgnoreCase(
                                productoDTO.getCodigo()
                        );

                if (productoConMismoCodigo.isPresent()
                        && !productoConMismoCodigo
                                .get()
                                .getId()
                                .equals(productoDTO.getId())) {

                    throw new IllegalArgumentException(
                            "Ya existe otro producto con el código: "
                                    + productoDTO.getCodigo()
                    );
                }
            }

        } else {

            /*
             * CREACIÓN
             */
            if (productoRepository
                    .findByCodigoIgnoreCase(productoDTO.getCodigo())
                    .isPresent()) {

                throw new IllegalArgumentException(
                        "Ya existe un producto con el código: "
                                + productoDTO.getCodigo()
                );
            }

            producto = new Producto();
        }

        producto.setCodigo(productoDTO.getCodigo());
        producto.setNombre(productoDTO.getNombre());
        producto.setMarca(productoDTO.getMarca());
        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setStock(productoDTO.getStock());
        producto.setImagenUrl(productoDTO.getImagenUrl());

        Categoria categoria = categoriaRepository
                .findById(productoDTO.getIdCategoria())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Categoría no encontrada con ID: "
                                        + productoDTO.getIdCategoria()
                        )
                );

        producto.setCategoria(categoria);

        Producto productoGuardado =
                productoRepository.save(producto);

        return convertToDto(productoGuardado);
    }

    @Override
    @Transactional
    public void deleteProducto(Integer id) {

        Producto producto = productoRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Producto no encontrado con ID: " + id
                        )
                );

        if (detallePedidoRepository.countByProductoId(id) > 0) {

            throw new IllegalArgumentException(
                    "No se puede eliminar el producto '"
                            + producto.getNombre()
                            + "' porque tiene ventas asociadas en pedidos."
            );
        }

        productoRepository.delete(producto);
    }

    @Override
    public List<ProductoMasVendidoDTO> getTopSellingProducts(
            int limit) {

        if (limit <= 0) {
            throw new IllegalArgumentException(
                    "El límite para los productos más vendidos debe ser mayor que cero."
            );
        }

        return detallePedidoRepository
                .findTopSellingProductsRaw()
                .stream()
                .limit(limit)
                .collect(Collectors.toList());
    }
}