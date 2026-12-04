package com.pasteleria.repository;

import com.pasteleria.domain.Postre;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostreRepository
        extends JpaRepository<Postre, Integer> {

    // Listar postres activos
    List<Postre> findByActivoTrueOrderByNombreAsc();

    // Consulta derivada por categoria
    List<Postre> findByCategoria_IdCategoriaAndActivoTrueOrderByNombreAsc(
            Integer id);

    // Consulta JPQL por rango de precios
    @Query("""
        SELECT p FROM Postre p
        WHERE p.existencias > 0
        AND p.precio BETWEEN :min AND :max
        """)
    List<Postre> rango(
            @Param("min") BigDecimal min,
            @Param("max") BigDecimal max);

    // Consulta SQL nativa para reporte de ventas
    @Query(value = """
        SELECT p.nombre,
               SUM(d.cantidad),
               SUM(d.cantidad * d.precio_historico)
        FROM postre p
        INNER JOIN detalle_pedido d
            ON p.id_postre = d.id_postre
        INNER JOIN pedido pe
            ON pe.id_pedido = d.id_pedido
        WHERE pe.estado <> 'Anulado'
        GROUP BY p.id_postre, p.nombre
        """, nativeQuery = true)
    List<Object[]> reporte();

    // Bloquear registro durante la compra
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Postre p WHERE p.idPostre = :id")
    Optional<Postre> bloquear(@Param("id") Integer id);

}