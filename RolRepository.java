package com.pasteleria.repository;
import com.pasteleria.domain.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.*; import java.util.*; import java.math.*; public interface RolRepository extends JpaRepository<Rol,Integer> { Optional<Rol> findByNombre(String nombre); }
