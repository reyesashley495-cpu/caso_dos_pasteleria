package com.pasteleria.domain;
import jakarta.persistence.*; import java.util.*; import java.math.*; import java.time.*;
@Entity @Table(name="categoria_postre") public class CategoriaPostre {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer idCategoria;
 public Integer getIdCategoria() {return idCategoria;}
 public void setIdCategoria(Integer valor) {this.idCategoria=valor;}
 @Column(unique=true,nullable=false,length=40) private String nombre;
 public String getNombre() {return nombre;}
 public void setNombre(String valor) {this.nombre=valor;}
  private String descripcion;
 public String getDescripcion() {return descripcion;}
 public void setDescripcion(String valor) {this.descripcion=valor;}
  private boolean activo;
 public boolean isActivo() {return activo;}
 public void setActivo(boolean valor) {this.activo=valor;}
 @OneToMany(mappedBy="categoria") private List<Postre> postres = new ArrayList<>();
 public List<Postre> getPostres() {return postres;}
 public void setPostres(List<Postre> valor) {this.postres=valor;}
}
