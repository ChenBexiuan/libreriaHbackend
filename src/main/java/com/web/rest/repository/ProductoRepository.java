package com.web.rest.repository;

import com.web.rest.model.Producto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository
        extends JpaRepository<Producto, Integer> {

    Optional<Producto> findByCodigoIgnoreCase(String codigo);

    List<Producto> findByNombreContainingIgnoreCase(
            String nombre
    );

    List<Producto> findByMarcaContainingIgnoreCase(
            String marca
    );

    List<Producto> findByCategoria_Id(
            Integer categoriaId
    );

    List<Producto>
    findByNombreContainingIgnoreCaseOrMarcaContainingIgnoreCaseOrCodigoContainingIgnoreCaseOrDescripcionContainingIgnoreCase(
            String nombre,
            String marca,
            String codigo,
            String descripcion
    );

    long countByCategoria_Id(Integer categoriaId);
}