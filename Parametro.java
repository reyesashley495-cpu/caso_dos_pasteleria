package com.pasteleria.domain;
import jakarta.persistence.*; import java.util.*; import java.math.*; import java.time.*;
@Entity @Table(name="parametro") public class Parametro {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer idParametro;
 public Integer getIdParametro() {return idParametro;}
 public void setIdParametro(Integer valor) {this.idParametro=valor;}
 @Column(unique=true) private String clave;
 public String getClave() {return clave;}
 public void setClave(String valor) {this.clave=valor;}
  private String valor;
 public String getValor() {return valor;}
 public void setValor(String valor) {this.valor=valor;}
  private String descripcion;
 public String getDescripcion() {return descripcion;}
 public void setDescripcion(String valor) {this.descripcion=valor;}
}
