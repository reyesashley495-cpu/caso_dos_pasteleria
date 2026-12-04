package com.pasteleria.domain;
import jakarta.persistence.*; import java.util.*; import java.math.*; import java.time.*;
@Entity @Table(name="rol") public class Rol {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer idRol;
 public Integer getIdRol() {return idRol;}
 public void setIdRol(Integer valor) {this.idRol=valor;}
 @Column(unique=true) private String nombre;
 public String getNombre() {return nombre;}
 public void setNombre(String valor) {this.nombre=valor;}
}
