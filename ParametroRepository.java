package com.pasteleria.repository;
import com.pasteleria.domain.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import jakarta.persistence.*; import java.util.*; import java.math.*; public interface ParametroRepository extends JpaRepository<Parametro,Integer> { Optional<Parametro> findByClave(String clave); }
