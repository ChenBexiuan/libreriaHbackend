package com.web.rest.controller;

import com.web.rest.dto.ProductoDTO;
import com.web.rest.dto.ProductoMasVendidoDTO;
import com.web.rest.dto.ProductoResponseDTO;
import com.web.rest.service.ProductoService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> getAllProductos() {
        List<ProductoResponseDTO> productos =
                productoService.getAllProductos();

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> getProductoById(
            @PathVariable Integer id) {

        ProductoResponseDTO producto =
                productoService.getProductoById(id);

        return ResponseEntity.ok(producto);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoResponseDTO>> buscarProductos(
            @RequestParam String termino) {

        List<ProductoResponseDTO> productos =
                productoService.buscarProductos(termino);

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<ProductoResponseDTO>> getProductosByCategoria(
            @PathVariable Integer idCategoria) {

        List<ProductoResponseDTO> productos =
                productoService.getProductosByCategoria(idCategoria);

        return ResponseEntity.ok(productos);
    }

    @GetMapping("/mas-vendidos")
    public ResponseEntity<List<ProductoMasVendidoDTO>> getTopSellingProducts(
            @RequestParam(defaultValue = "10") int limit) {

        List<ProductoMasVendidoDTO> productos =
                productoService.getTopSellingProducts(limit);

        return ResponseEntity.ok(productos);
    }

    /*
     * CREAR PRODUCTO
     * POST /api/productos
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> createProducto(
            @Valid @RequestBody ProductoDTO productoDTO) {

        productoDTO.setId(null);

        ProductoResponseDTO producto =
                productoService.saveProducto(productoDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(producto);
    }

    /*
     * ACTUALIZAR PRODUCTO
     * PUT /api/productos/{id}
     */
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> updateProducto(
            @PathVariable Integer id,
            @Valid @RequestBody ProductoDTO productoDTO) {

        productoDTO.setId(id);

        ProductoResponseDTO producto =
                productoService.saveProducto(productoDTO);

        return ResponseEntity.ok(producto);
    }

    /*
     * ELIMINAR PRODUCTO
     * DELETE /api/productos/{id}
     */
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(
            @PathVariable Integer id) {

        productoService.deleteProducto(id);

        return ResponseEntity.noContent().build();
    }
}