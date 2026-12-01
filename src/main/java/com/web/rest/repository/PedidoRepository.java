package com.web.rest.repository;

import com.web.rest.model.Pedido;
import com.web.rest.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    List<Pedido> findByUsuario(Usuario usuario);

    List<Pedido> findByEstado(Pedido.EstadoPedido estado);

    @Query("SELECT DISTINCT p FROM Pedido p " +
           "LEFT JOIN FETCH p.usuario " +
           "LEFT JOIN FETCH p.metodoPago " +
           "LEFT JOIN FETCH p.detalles d " +
           "LEFT JOIN FETCH d.producto " +
           "WHERE p.fecha BETWEEN :inicio AND :fin " +
           "ORDER BY p.fecha DESC")
    List<Pedido> findByFechaBetweenWithDetails(@Param("inicio") LocalDateTime inicio,
                                               @Param("fin") LocalDateTime fin);
}