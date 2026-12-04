package com.pasteleria.repository;
import com.pasteleria.domain.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.*; import java.util.*; import java.math.*; public interface PedidoRepository extends JpaRepository<Pedido,Integer> { List<Pedido> findByUsuario_UsernameOrderByFechaDesc(String username); }
